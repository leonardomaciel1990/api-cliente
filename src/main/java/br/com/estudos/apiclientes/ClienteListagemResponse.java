package br.com.estudos.apiclientes;

import java.util.List;

public record ClienteListagemResponse(int totalClientes, List<Cliente> clientes) {
}
