package com.portalvotos.service;

import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
public class PythonExecutorService {

    private final long TIMEOUT_SECONDS = 60;

    // Valida que la ruta esté dentro de python-scripts/exports para evitar path traversal
    public boolean validarRutaExport(File f, File exportsDir) throws Exception {
        String canonicalParent = exportsDir.getCanonicalPath();
        String canonicalFile = f.getCanonicalPath();
        return canonicalFile.startsWith(canonicalParent);
    }

    public ProcessResult ejecutarScript(String pythonBinary, String scriptPath, List<String> args, File exportsDir) throws Exception {
        File script = new File(scriptPath);
        if (!script.exists()) throw new IllegalArgumentException("Script no encontrado: " + scriptPath);

        // validar argumentos que son rutas: si contienen exportsDir
        for (String a : args) {
            if (a.startsWith("/")) {
                File fa = new File(a);
                if (!validarRutaExport(fa, exportsDir)) throw new IllegalArgumentException("Ruta no permitida: " + a);
            }
        }

        List<String> cmd = new ArrayList<>();
        cmd.add(pythonBinary == null ? "python3" : pythonBinary);
        cmd.add(script.getAbsolutePath());
        cmd.addAll(args);

        ProcessBuilder pb = new ProcessBuilder(cmd);
        pb.redirectErrorStream(true);
        Process p = pb.start();

        boolean finished = p.waitFor(TIMEOUT_SECONDS, TimeUnit.SECONDS);
        StringBuilder out = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
            String line;
            while ((line = br.readLine()) != null) out.append(line).append('\n');
        }

        if (!finished) {
            p.destroyForcibly();
            return new ProcessResult(-1, out.toString(), "TIMEOUT");
        }

        return new ProcessResult(p.exitValue(), out.toString(), "OK");
    }

    public static class ProcessResult {
        public final int exitCode;
        public final String output;
        public final String status;
        public ProcessResult(int exitCode, String output, String status) {
            this.exitCode = exitCode; this.output = output; this.status = status;
        }
    }
}
