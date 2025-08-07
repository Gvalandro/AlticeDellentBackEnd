package com.altice;

import jakarta.enterprise.context.ApplicationScoped;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

@ApplicationScoped
public class LabseqService {

    // Cache com HashMap para ser "intermediario" e nao cache somente do resultado final
    private Map<Long, BigInteger> cache = new HashMap<>();

    public LabseqService() {
        // Base Case da sequencia Inicial
        cache.put(0L, BigInteger.ZERO);
        cache.put(1L, BigInteger.ONE);
        cache.put(2L, BigInteger.ZERO);
        cache.put(3L, BigInteger.ONE);
    }
    //Big Integer pq Long daria OverFlow para n muito grandes ex.: n = 1000000
    public BigInteger calculate(long n) {
        // Confere no HashMap se ja fpoi calculado antes
        if (cache.containsKey(n)) {
            return cache.get(n);
        }

        // Faz calculo de forma Iterativa para fazer uso do CACHE
        return calculateUsingCache(n);
    }

    private BigInteger calculateUsingCache(long n) {
        // Busca o maior valor calculado
        long start = 3;
        for (long i = 4; i <= n; i++) {
            if (cache.containsKey(i)) {
                start = i;
            }
        }

        // Calcula a partir do maior
        for (long i = start + 1; i <= n; i++) {
            BigInteger val1 = cache.get(i - 4);
            BigInteger val2 = cache.get(i - 3);
            BigInteger result = val1.add(val2);

            // Salva
            cache.put(i, result);
        }

        return cache.get(n);
    }
}