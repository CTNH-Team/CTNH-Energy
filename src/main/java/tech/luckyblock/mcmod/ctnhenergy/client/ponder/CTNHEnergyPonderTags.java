package tech.luckyblock.mcmod.ctnhenergy.client.ponder;

import net.createmod.ponder.api.registration.PonderTagRegistrationHelper;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

import appeng.api.ids.AEBlockIds;
import appeng.api.ids.AEPartIds;
import appeng.api.util.AEColor;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.AEParts;
import tech.luckyblock.mcmod.ctnhenergy.CTNHEnergy;
import tech.vixhentx.mcmod.ctnhlib.client.ponder.CTNHPonderItemTags;
import tech.vixhentx.mcmod.ctnhlib.client.ponder.CTNHPonderTagHelper;
import tech.vixhentx.mcmod.ctnhlib.client.ponder.PonderTagItemGroups;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

import static tech.luckyblock.mcmod.ctnhenergy.CTNHEnergy.REGISTRATE;

public final class CTNHEnergyPonderTags {

    public static final ResourceLocation AEOriginal = ResourceLocation.tryBuild(CTNHEnergy.MODID, "ae_original");

    private static final List<ResourceLocation> CABLES = Stream.of(AEPartIds.CABLE_GLASS, AEPartIds.CABLE_COVERED,
            AEPartIds.CABLE_DENSE_COVERED, AEPartIds.CABLE_SMART, AEPartIds.CABLE_DENSE_SMART)
            .flatMap(parts -> parts.values().stream())
            .toList();

    private static final List<TagKey<Item>> CABLE_ITEM_TAGS = Stream
            .of("glass_cable", "covered_cable", "covered_dense_cable", "smart_cable", "smart_dense_cable")
            .map(path -> TagKey.create(Registries.ITEM, ResourceLocation.tryBuild("ae2", path)))
            .toList();

    static List<ResourceLocation> cableComponents() {
        return CTNHPonderItemTags.components(CABLES, CABLE_ITEM_TAGS);
    }

    public static void register(PonderTagRegistrationHelper<ResourceLocation> helper) {
        CTNHPonderTagHelper.registerTag(REGISTRATE, helper, AEOriginal,
                "AE Original", "AE原版",
                "Ponders on original Applied Energistics 2 blocks and parts", "AE2原版方块与部件思索")
                .addToIndex()
                .item(AEItems.CERTUS_QUARTZ_CRYSTAL.asItem(), true, false)
                .register();

        var aeTag = helper.addToTag(AEOriginal);
        // 破坏面板
        aeTag.add(AEPartIds.ANNIHILATION_PLANE);
        // 赛特斯石英母岩
        aeTag.add(AEBlockIds.FLAWLESS_BUDDING_QUARTZ);
        aeTag.add(AEBlockIds.FLAWED_BUDDING_QUARTZ);
        aeTag.add(AEBlockIds.CHIPPED_BUDDING_QUARTZ);
        aeTag.add(AEBlockIds.DAMAGED_BUDDING_QUARTZ);
        aeTag.add(AEItems.CERTUS_QUARTZ_CRYSTAL.id());
        // 线缆 (所有颜色)
        cableComponents().forEach(aeTag::add);
        for (var family : List.of(AEParts.GLASS_CABLE, AEParts.COVERED_CABLE, AEParts.COVERED_DENSE_CABLE,
                AEParts.SMART_CABLE, AEParts.SMART_DENSE_CABLE)) {
            var items = Arrays.stream(AEColor.values())
                    .sorted(Comparator.comparing(color -> color != AEColor.TRANSPARENT))
                    .map(family::item)
                    .toList();
            PonderTagItemGroups.addGroup(AEOriginal, items);
        }
        // ME控制器
        aeTag.add(AEBlockIds.CONTROLLER);
        // 合成处理器
        aeTag.add(AEBlockIds.CRAFTING_UNIT);
        // 成型面板
        aeTag.add(AEPartIds.FORMATION_PLANE);
        // 输入/输出总线
        aeTag.add(AEPartIds.IMPORT_BUS);
        aeTag.add(AEPartIds.EXPORT_BUS);
        // ME接口
        aeTag.add(AEBlockIds.INTERFACE);
        aeTag.add(AEPartIds.INTERFACE);
        // IO端口
        aeTag.add(AEBlockIds.IO_PORT);
        // 分子装配室
        aeTag.add(AEBlockIds.MOLECULAR_ASSEMBLER);
        // 样板供应器
        aeTag.add(AEBlockIds.PATTERN_PROVIDER);
        aeTag.add(AEPartIds.PATTERN_PROVIDER);
        // 量子网桥
        aeTag.add(AEBlockIds.QUANTUM_RING);
        aeTag.add(AEBlockIds.QUANTUM_LINK);
        // 存储总线
        aeTag.add(AEPartIds.STORAGE_BUS);
    }

    private CTNHEnergyPonderTags() {}
}
