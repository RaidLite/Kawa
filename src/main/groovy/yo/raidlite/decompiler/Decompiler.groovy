package yo.raidlite.decompiler

import org.jd.core.v1.ClassFileToJavaSourceDecompiler
import org.jd.core.v1.api.Decompiler as JavaDecompiler
import org.jd.core.v1.api.loader.Loader
import java.util.jar.JarEntry
import java.util.jar.JarFile

import static yo.raidlite.utils.Tools.*

@SuppressWarnings('unused')
class Decompiler {

    static void init() {
        File gameJar = new File(_output as String)
        File out = new File('libs', 'out')
        if (!gameJar.isFile()) throw new FileNotFoundException('Не найден: ' + gameJar.absolutePath)
        out.mkdirs()
        JarFile jar = new JarFile(gameJar)

        try {
            Loader loader = new JarLoader(jar)
            JavaDecompiler javaSourceDecompiler = new ClassFileToJavaSourceDecompiler()
            List<JarEntry> entries = jar.entries().findAll { JarEntry entry -> !entry.directory && entry.name.endsWith('.class') && entry.name.startsWith(_package as String) && !entry.name.contains('$') && !entry.name.contains('module-info') && !entry.name.contains('package-info') } as List<JarEntry>

            for (JarEntry entry : entries) {
                String cls = entry.name.substring 0, entry.name.length() - 6
                SourcePrinter printer = new SourcePrinter()
                javaSourceDecompiler.decompile loader, printer, cls
                String source = printer.source
                File file = new File(out, cls + '.java')
                file.parentFile.mkdirs()
                file.setText source, 'UTF-8'
                println 'Decompiled: ' + cls
            }
        } finally {
            jar.close()
        }
    }
}