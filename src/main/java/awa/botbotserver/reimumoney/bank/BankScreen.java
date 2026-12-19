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
    private static final int TITLE_COLOR = 0xFFF7F1E8;
    private static final int SUBTITLE_COLOR = 0xFFC9BDB3;
    private static final int INK_COLOR = 0xFF2A2323;
    private static final int MUTED_COLOR = 0xFF786B64;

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
        graphics.text(font, Component.translatable("gui.rumemoney.total_balance"), 16, 55, MUTED_COLOR, false);

        long total = menu.getBalance();
        String amount = Currency.format(total);
        float scale = Math.min(2.0F, 208.0F / Math.max(1, font.width(amount)));
        graphics.pose().pushMatrix();
        graphics.pose().translate(16.0F, 68.0F);
        graphics.pose().scale(scale, scale);
        graphics.text(font, amount, 0, 0, INK_COLOR, false);
        graphics.pose().popMatrix();

        Currency.Breakdown breakdown = Currency.breakdown(total);
        drawRow(graphics, "gold", breakdown.gold(), 100);
        drawRow(graphics, "copper", breakdown.copper(), 117);
        drawRow(graphics, "iron", breakdown.iron(), 134);
        drawRow(graphics, "aluminum", breakdown.aluminum(), 151);
        graphics.centeredText(font, Component.translatable("gui.rumemoney.exchange_rate"), 128, 168, MUTED_COLOR);
    }

    private void drawRow(GuiGraphicsExtractor graphics, String name, long count, int y) {
        graphics.text(font, Component.translatable("gui.rumemoney." + name), 26, y, INK_COLOR, false);
        String value = Currency.format(count);
        graphics.text(font, value, 238 - font.width(value), y, INK_COLOR, false);
    }
}
