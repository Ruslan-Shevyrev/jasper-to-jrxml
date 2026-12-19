package com.ruslanshevyrev.jaspertojrxml;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.engine.xml.JRXmlWriter;

public class JasperToJrxmlConverter {
    public void convert(File source, File destination) throws JRException, IOException {
        Object report = JRLoader.loadObject(source);
        if (!(report instanceof JasperReport)) {
            throw new JRException("The selected file does not contain a compiled JasperReport.");
        }
        Path output = destination.toPath().toAbsolutePath();
        Path temporaryFile = Files.createTempFile(output.getParent(), "jasper-", ".jrxml");
        try {
            JRXmlWriter.writeReport((JasperReport) report, temporaryFile.toString(), "UTF-8");
            Files.move(temporaryFile, output, StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temporaryFile);
        }
    }
}
