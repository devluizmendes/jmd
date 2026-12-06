package com.JMD.JMD.usuario.business;

import com.JMD.JMD.usuario.infrastructure.entity.Cliente;
import com.JMD.JMD.usuario.infrastructure.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public Cliente salvar(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    public Cliente buscarPorId(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado com o ID: " + id));
    }

    public Cliente atualizar(Long id, Cliente clienteAtualizado) {
        Cliente clienteExistente = buscarPorId(id);
        clienteExistente.setNome(clienteAtualizado.getNome());
        clienteExistente.setCnpj(clienteAtualizado.getCnpj());
        clienteExistente.setEndereco(clienteAtualizado.getEndereco());
        return clienteRepository.save(clienteExistente);
    }

    public void deletar(Long id) {
        Cliente clienteExistente = buscarPorId(id);
        clienteRepository.delete(clienteExistente);
    }
}
