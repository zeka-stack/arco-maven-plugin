package dev.dong4j.zeka.maven.plugin.common.util;

import dev.dong4j.zeka.maven.plugin.common.Plugins;
import dev.dong4j.zeka.maven.plugin.common.enums.ModuleType;
import lombok.experimental.UtilityClass;
import org.apache.commons.lang3.EnumUtils;
import org.apache.maven.project.MavenProject;
import org.jetbrains.annotations.NotNull;

/**
 * 在同一 MavenProject 的多个 Mojo 之间传递模块类型。并行 reactor 中，
 * 每个项目有独立的属性表，且字符串值可以跨插件的 class realm 读取。
 *
 * @author dong4j
 * @version 1.0.0
 * @email "mailto:dongshijie@gmail.com"
 * @date 2020.05.01 20:15
 * @since 1.0.0
 */
@UtilityClass
public class PluginUtils {

    /** 读取 validate 阶段为当前项目识别的类型，尚未识别时返回 null。 */
    public static ModuleType moduleType(@NotNull MavenProject project) {
        return EnumUtils.getEnum(ModuleType.class, project.getProperties().getProperty(Plugins.MODULE_TYPE));
    }

    /** 将模块类型保存在当前项目中，供后续打包阶段的插件读取。 */
    public static void moduleType(@NotNull MavenProject project, @NotNull ModuleType type) {
        project.getProperties().setProperty(Plugins.MODULE_TYPE, type.name());
    }
}
