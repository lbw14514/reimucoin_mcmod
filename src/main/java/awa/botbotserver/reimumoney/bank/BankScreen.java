package awa.botbotserver.reimumoney.bank;

import awa.botbotserver.reimumoney.MoneyMod;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class BankScreen extends AbstractContainerScreen<BankMenu> {
    private static final ResourceLocation BACKGROUND =
            ResourceLocation.fromNamespaceAndPath(MoneyMod.MOD_ID, "textures/gui/bank.png");
    private static final int TITLE_COLOR = 0xFFF7F1E8;
    private static final int SUBTITLE_COLOR = 0xFFC9BDB3;
    private static final int INK_COLOR = 0xFF2A2323;
    private static final int MUTED_COLOR = 0xFF786B64;

    public BankScreen(BankMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        this.imageWidth = 256;
        this.imageHeight = 180;
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        graphics.blit(BACKGROUND, leftPos, topPos, 0.0F, 0.0F, imageWidth, imageHeight, 256, 180);
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.drawString(font, title, 42, 13, TITLE_COLOR, false);
        graphics.drawString(font, Component.translatable("gui.rumemoney.subtitle"), 42, 27, SUBTITLE_COLOR, false);
        graphics.drawString(font, Component.translatable("gui.rumemoney.total_balance"), 16, 55, MUTED_COLOR, false);

        long total = menu.getBalance();
        String amount = Currency.format(total);
        float scale = Math.min(2.0F, 208.0F / Math.max(1, font.width(amount)));
        graphics.pose().pushPose();
        graphics.pose().translate(16.0F, 68.0F, 0.0F);
        graphics.pose().scale(scale, scale, 1.0F);
        graphics.drawString(font, amount, 0, 0, INK_COLOR, false);
        graphics.pose().popPose();

        Currency.Breakdown breakdown = Currency.breakdown(total);
        drawRow(graphics, "gold", breakdown.gold(), 100);
        drawRow(graphics, "copper", breakdown.copper(), 117);
        drawRow(graphics, "iron", breakdown.iron(), 134);
        drawRow(graphics, "aluminum", breakdown.aluminum(), 151);
        graphics.drawCenteredString(font, Component.translatable("gui.rumemoney.exchange_rate"), 128, 168, MUTED_COLOR);
    }

    private void drawRow(GuiGraphics graphics, String name, long count, int y) {
        graphics.drawString(font, Component.translatable("gui.rumemoney." + name), 26, y, INK_COLOR, false);
        String value = Currency.format(count);
        graphics.drawString(font, value, 238 - font.width(value), y, INK_COLOR, false);
    }
}
