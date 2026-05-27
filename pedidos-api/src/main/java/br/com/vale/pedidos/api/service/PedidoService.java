package br.com.vale.pedidos.api.service;

import br.com.vale.pedidos.api.entity.Pedido;
import br.com.vale.pedidos.api.entity.enums.Status;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PedidoService {

    private final Logger logger = LoggerFactory.getLogger(PedidoService.class);

    @Value("${rabbitmq.exchange.name}")
    private String exchangeName;

    private final RabbitTemplate rabbitTemplate;

    public PedidoService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public Pedido enfileirarPedido(Pedido pedido) {
        if (pedido.getId() == null) pedido.setId(UUID.randomUUID());

        if (pedido.getItens() != null) {
            pedido.getItens().forEach(item -> {
                if (item.getId() == null) {
                    item.setId(UUID.randomUUID());
                }
                if (item.getProduto() != null && item.getProduto().getId() == null) {
                    item.getProduto().setId(UUID.randomUUID());
                }
            });
        }

        if (pedido.getDataHora() == null) pedido.setDataHora(LocalDateTime.now());

        if (pedido.getStatus() == null) pedido.setStatus(Status.EM_PROCESSAMENTO);

        rabbitTemplate.convertAndSend(exchangeName, "", pedido);
        logger.info("Pedido enfileirado: {}", pedido.toString());
        return pedido;
    }
}
