package br.com.techtaste.ms_pedidos.controller;

import br.com.techtaste.ms_pedidos.dto.PedidoRequestDto;
import br.com.techtaste.ms_pedidos.dto.PedidoResponseDto;
import br.com.techtaste.ms_pedidos.service.PedidoService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {
    @Autowired
    private PedidoService pedidoService;

    @PostMapping
    @CircuitBreaker(name = "verificaAutorizacao", fallbackMethod = "erroAoCadastrarPedido")
    public ResponseEntity<PedidoResponseDto> cadastrarPedido (@RequestBody @Valid PedidoRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pedidoService.cadastrarPedido(dto,false));

    }
    public ResponseEntity<PedidoResponseDto> erroAoCadastrarPedido(@RequestBody @Valid PedidoRequestDto pedidoDto, Exception e) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pedidoService.cadastrarPedido(pedidoDto, true));
    }
        @GetMapping
    public List<PedidoResponseDto> obterTodos() {
        return pedidoService.obterTodos();
    }

}
