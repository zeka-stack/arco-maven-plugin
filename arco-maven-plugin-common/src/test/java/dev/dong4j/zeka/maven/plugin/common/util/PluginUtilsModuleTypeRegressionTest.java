package dev.dong4j.zeka.maven.plugin.common.util;

import dev.dong4j.zeka.maven.plugin.common.enums.ModuleType;
import org.apache.maven.project.MavenProject;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** 验证同一 reactor 中，另一模块完成 validate 后仍能按本模块的类型打包。 */
class PluginUtilsModuleTypeRegressionTest {

    /** 固定交错顺序，重现两个打包线程均已完成类型识别的时刻。 */
    @Test
    void retainsApplicationTypeAfterLibraryIsClassified() {
        MavenProject application = new MavenProject();
        MavenProject library = new MavenProject();
        PluginUtils.moduleType(application, ModuleType.DELOPY);
        PluginUtils.moduleType(library, ModuleType.DEPEND);
        assertEquals(ModuleType.DELOPY, PluginUtils.moduleType(application), "application package phase");
        assertEquals(ModuleType.DEPEND, PluginUtils.moduleType(library), "library package phase");
    }
}
