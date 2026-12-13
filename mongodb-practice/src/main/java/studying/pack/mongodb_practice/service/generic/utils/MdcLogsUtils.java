package studying.pack.mongodb_practice.service.generic.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.util.function.Supplier;

/*
    Classe criada com o intuito de praticar Logs com SLF4J + MDC, simulando um ambiente corporativo e maduro relacionado a logs de aplicacao.
 */
@Component
public class MdcLogsUtils {

    private static final Logger log = LoggerFactory.getLogger(MdcLogsUtils.class);

    public <T> T executeWithContext(String chave, String valor, Supplier<T> action) {
        String valorAntigo = MDC.get(chave);
        //Etiquetando de forma temporaria a operacao
        MDC.put(chave, valor);

        long start = System.currentTimeMillis();
        log.info("[executeWithContext] - Iniciando chamada de API...");
        try {

            T result = action.get(); //Executa funcao e pega resultado
            log.info("[executeWithContext] - Sucesso na execucao, retornando resposta. timeMs={}", System.currentTimeMillis() - start);
            return result;

        } catch (Exception e) {
            log.error("Erro durante a execucao da operacao = {}", System.currentTimeMillis() - start, e);
            throw e;
        } finally {
            //Aqui ficou abstrato quando seria util essa validacoa, mas no trampo eu vejo isso. (amanha)
            if(valorAntigo != null) {
                MDC.put(chave, valorAntigo);
            } else {
                MDC.remove(chave);
            }
        }
    }

 }
