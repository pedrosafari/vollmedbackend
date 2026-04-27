package br.com.vollmed.Api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.vollmed.Api.model.medico.DadosCadastroMedico;
import br.com.vollmed.Api.model.medico.Medico;
import br.com.vollmed.Api.model.medico.MedicoRepository;
import jakarta.transaction.Transactional;

@RestController // Spring web - Informa para o SpringBoot que a classe é um controller(GET/POST/PUT/DELETE)
@RequestMapping("medicos") // Spring web - Cria um caminho ou endpoint para a classe abaixo.
public class MedicoController {

    @Autowired
    private MedicoRepository medicoRepository;

    @PostMapping // SPRING WEB -Informa que o método é do tipo POST(CADASTRAR)
    @Transactional
    public void cadastrar(@RequestBody DadosCadastroMedico dados) {
        medicoRepository.save(new Medico(dados));
    }


    @GetMapping  // spring web - informa que o metodo e do tipo GET(LEITURA)
    public List<Medico> listar() {
        return medicoRepository.findAll();
    }
}

    // @GetMapping
    // public List<DadosListagemMedico> listarMedicos() {

