package br.com.faculdade.sistemafilas.controller;
import br.com.faculdade.sistemafilas.datamining.DataMiningService;
import br.com.faculdade.sistemafilas.olap.model.FatoAtendimento;
import br.com.faculdade.sistemafilas.olap.repository.FatoAtendimentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/api/demonstracao")
@RequiredArgsConstructor
public class DemonstracaoController {
    private final FatoAtendimentoRepository fatoAtendimentoRepository;
    private final DataMiningService dataMiningService;
    @GetMapping("/dw/fatos")
    public ResponseEntity<List<FatoAtendimento>> listarFatosDoDW() {
        return ResponseEntity.ok(fatoAtendimentoRepository.findAll());
    }
    @GetMapping("/datamining/analisar")
    public ResponseEntity<Map<String, Object>> rodarDataMining() {
        return ResponseEntity.ok(dataMiningService.analisarPadroesDeSuperlotacao());
    }
}
