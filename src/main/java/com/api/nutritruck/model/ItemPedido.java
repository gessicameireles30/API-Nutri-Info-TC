package com.api.nutritruck.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "item_pedido")
public class ItemPedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 🔗 Pedido
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pedido_id", nullable = false)
    private Pedido pedido;

    // 🔗 Prato
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "prato_id", nullable = false)
    private Prato prato;

    @Column(nullable = false)
    private Integer quantidade;

    @Column(name = "preco_unitario", nullable = false, precision = 10, scale = 2)
    private BigDecimal precoUnitario;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal subtotal;

    public ItemPedido() {}

    public ItemPedido(Pedido pedido, Prato prato, Integer quantidade) {
        this.pedido = pedido;
        this.prato = prato;
        this.quantidade = quantidade;
        this.precoUnitario = BigDecimal.valueOf(prato.getPreco()); // BigDecimal
        calcularSubtotal();
    }

    // ✅ Regra de negócio centralizada
    public void calcularSubtotal() {
        if (precoUnitario != null && quantidade != null) {
            this.subtotal = precoUnitario.multiply(BigDecimal.valueOf(quantidade));
        }
    }

    // ===== GETTERS =====

    public Long getId() {
        return id;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public Prato getPrato() {
        return prato;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public BigDecimal getPrecoUnitario() {
        return precoUnitario;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    // ===== SETTERS =====

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public void setPrato(Prato prato) {
        this.prato = prato;
        this.precoUnitario = BigDecimal.valueOf(prato.getPreco());
        calcularSubtotal();
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
        calcularSubtotal();
    }

    public void setPrecoUnitario(BigDecimal precoUnitario) {
        this.precoUnitario = precoUnitario;
        calcularSubtotal();
    }
}