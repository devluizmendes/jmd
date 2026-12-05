package com.JMD.JMD.usuario.business;

import com.JMD.JMD.usuario.infrastructure.entity.NotaFiscal;
import com.JMD.JMD.usuario.infrastructure.repository.NotaFiscalRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.weaver.ast.Not;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NotaFiscalService {
    private final NotaFiscalRepository notaFiscalRepository;

    public NotaFiscal salvar(NotaFiscal notaFiscal){
        return notaFiscalRepository.save(notaFiscal);
    }
    public List<NotaFiscal> listarTodos(){
        return notaFiscalRepository.findAll();
    }
    public NotaFiscal buscarPorId(Long id){
        return notaFiscalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Não foi encontrado"));
    }
    public NotaFiscal alterar(Long id, NotaFiscal notaFiscalAtualizada){
        NotaFiscal notaFiscalExistente = buscarPorId(id);
        notaFiscalExistente.setNumero(notaFiscalAtualizada.getNumero());
        notaFiscalExistente.setConteiner(notaFiscalAtualizada.getConteiner());
        notaFiscalExistente.setPeso(notaFiscalAtualizada.getPeso());
        notaFiscalExistente.setProduto(notaFiscalAtualizada.getProduto());
        notaFiscalExistente.setRemetente(notaFiscalAtualizada.getRemetente());
        notaFiscalExistente.setValor(notaFiscalAtualizada.getValor());
        return notaFiscalRepository.save(notaFiscalExistente);
    }
    public void deletar(Long id){
        NotaFiscal notaFiscal = buscarPorId(id);
        notaFiscalRepository.delete(notaFiscal);
    }

}
