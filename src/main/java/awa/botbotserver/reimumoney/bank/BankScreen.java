package awa.botbotserver.reimumoney.bank;

import awa.botbotserver.reimumoney.MoneyMod;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class BankScreen extends AbstractContainerScreen<BankMenu> {
    private static final Identifier BACKGROUND =
            Identifier.fromNamespaceAndPath(MoneyMod.MOD_ID, "textures/gui/bank.png");
    private static final Identifier GOLD_ICON = coinIcon("gold");
    private static final Identifier COPPER_ICON = coinIcon("copper");
    private static final Identifier IRON_ICON = coinIcon("iron");
    private static final Identifier ALUMINUM_ICON = coinIcon("aluminum");
    private static final int TITLE_COLOR = 0xFFF7F1E8;
    private static final int SUBTITLE_COLOR = 0xFFC9BDB3;
    private static final int INK_COLOR = 0xFF2A2323;
    private static final int MUTED_COLOR = 0xFF786B64;
    private static final int PAPER_COLOR = 0xFFF4EDE3;
    private static final int CARD_COLOR = 0xFFEDE4D7;

    public BankScreen(BankMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title, 256, 180);
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        super.extractBackground(graphics, mouseX, mouseY, partialTick);
        graphics.blit(RenderPipelines.GUI_TEXTURED, BACKGROUND, leftPos, topPos, 0.0F, 0.0F,
                imageWidth, imageHeight, 256, 180);
    }

    @Override
    protected void extractLabels(GuiGraphicsExtractor graphics, int mouseX, int mouseY) {
        graphics.text(font, title, 42, 13, TITLE_COLOR, false);
        graphics.text(font, Component.translatable("gui.rumemoney.subtitle"), 42, 27, SUBTITLE_COLOR, false);
        graphics.text(font, Component.translatable("gui.rumemoney.balance_overview"), 16, 55, MUTED_COLOR, false);

        String headline = Component.translatable("gui.rumemoney.separate_accounts").getString();
        float headlineScale = Math.min(1.5F, 208.0F / Math.max(1, font.width(headline)));
        graphics.pose().pushMatrix();
        graphics.pose().translate(16.0F, 68.0F);
        graphics.pose().scale(headlineScale, headlineScale);
        graphics.text(font, headline, 0, 0, INK_COLOR, false);
        graphics.pose().popMatrix();

        // 盖住原四行细列表 用大图标卡片替代 原背景文件保持不变
        graphics.fill(8, 96, 248, 165, PAPER_COLOR);
        drawCoinEntry(graphics, "gold", GOLD_ICON, menu.getAmount(CoinType.GOLD), 8, 96);
        drawCoinEntry(graphics, "copper", COPPER_ICON, menu.getAmount(CoinType.COPPER), 132, 96);
        drawCoinEntry(graphics, "iron", IRON_ICON, menu.getAmount(CoinType.IRON), 8, 132);
        drawCoinEntry(graphics, "aluminum", ALUMINUM_ICON, menu.getAmount(CoinType.ALUMINUM), 132, 132);
        graphics.centeredText(font, Component.translatable("gui.rumemoney.separate_note"), 128, 168, MUTED_COLOR);
    }

    private void drawCoinEntry(GuiGraphicsExtractor graphics, String name, Identifier icon, long count, int x, int y) {
        graphics.fill(x, y, x + 116, y + 32, CARD_COLOR);
        graphics.blit(RenderPipelines.GUI_TEXTURED, icon, x + 2, y, 0.0F, 0.0F, 32, 32, 128, 128, 128, 128);
        graphics.text(font, Component.translatable("gui.rumemoney." + name), x + 40, y + 4, INK_COLOR, false);
        String value = Currency.format(count);
        float scale = Math.min(1.5F, 72.0F / Math.max(1, font.width(value)));
        graphics.pose().pushMatrix();
        graphics.pose().translate(x + 40.0F, y + 16.0F);
        graphics.pose().scale(scale, scale);
        graphics.text(font, value, 0, 0, INK_COLOR, false);
        graphics.pose().popMatrix();
    }

    private static Identifier coinIcon(String name) {
        return Identifier.fromNamespaceAndPath(MoneyMod.MOD_ID, "textures/gui/coins/" + name + ".png");
    }
}
