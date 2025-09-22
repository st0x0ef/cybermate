package com.st0x0ef.cybermate.common.network;

import com.st0x0ef.cybermate.CyberMate;
import com.st0x0ef.cybermate.common.entities.CyberMateEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.util.Objects;
import java.util.UUID;

public record SyncCyberMateData(UUID player, int entity) implements CustomPacketPayload {

    public static final ResourceLocation CHANNEL = ResourceLocation.fromNamespaceAndPath(CyberMate.MODID, "sync_cybermate_data");
    public static final Type<SyncCyberMateData> TYPE = new Type<>(CHANNEL);
    public static final StreamCodec<FriendlyByteBuf, SyncCyberMateData> STREAM_CODEC = StreamCodec.ofMember(SyncCyberMateData::encode, SyncCyberMateData::new);


    @Override
    public Type<SyncCyberMateData> type() {
        return TYPE;
    }

    public SyncCyberMateData(FriendlyByteBuf buf) {
        this(buf.readUUID(), buf.readInt());
    }

    public void encode(FriendlyByteBuf buf) {
        buf.writeUUID(this.player());
        buf.writeInt(this.entity());
    }

    public static void handle(SyncCyberMateData packet, IPayloadContext context) {
        Minecraft mc = Minecraft.getInstance();
        CyberMate.LOGGER.error("1");
        if (mc.level != null) {
            CyberMate.LOGGER.error("2");
            CyberMateEntity cyberMate = (CyberMateEntity) mc.level.getEntity(packet.entity());
            if (cyberMate != null) {
                CyberMate.LOGGER.error("3");
                cyberMate.setOwner(Objects.requireNonNull(mc.level.getPlayerByUUID(packet.player())));
            }

        }

    }
}