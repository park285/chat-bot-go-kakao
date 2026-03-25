package com.kakao.talk.drawer.warehouse.repository.api.data;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.Y0;
import Qy0.i0;
import iq.EnumC2825b;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: ChatLogForShare.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b(\b\u0087\b\u0018\u0000 H2\u00020\u0001:\u0002$HBs\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010%\u0012\u0004\b(\u0010)\u001a\u0004\b&\u0010'R \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010%\u0012\u0004\b,\u0010)\u001a\u0004\b+\u0010'R \u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010-\u0012\u0004\b.\u0010)\u001a\u0004\b*\u0010\u001fR \u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b/\u0010%\u0012\u0004\b1\u0010)\u001a\u0004\b0\u0010'R \u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b2\u00103\u0012\u0004\b5\u0010)\u001a\u0004\b4\u0010\u001dR\"\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b6\u00103\u0012\u0004\b7\u0010)\u001a\u0004\b$\u0010\u001dR \u0010\f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b8\u0010%\u0012\u0004\b:\u0010)\u001a\u0004\b9\u0010'R\"\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b;\u0010<\u0012\u0004\b?\u0010)\u001a\u0004\b=\u0010>R\"\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b@\u0010A\u0012\u0004\bD\u0010)\u001a\u0004\bB\u0010CR \u0010\u000f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bE\u0010%\u0012\u0004\bG\u0010)\u001a\u0004\bF\u0010'¨\u0006I"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/repository/api/data/ChatLogForShare;", "", "", "seen0", "", "chatId", "id", "type", "authorId", "", "message", "attachment", "sendAt", "referer", "prevId", "msgId", "LQy0/T0;", "serializationConstructorMarker", "<init>", "(IJJIJLjava/lang/String;Ljava/lang/String;JLjava/lang/Integer;Ljava/lang/Long;JLQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "c", "(Lcom/kakao/talk/drawer/warehouse/repository/api/data/ChatLogForShare;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getChatId", "()J", "getChatId$annotations", "()V", "b", "getId", "getId$annotations", "I", "getType$annotations", "d", "getAuthorId", "getAuthorId$annotations", "e", "Ljava/lang/String;", "getMessage", "getMessage$annotations", "f", "getAttachment$annotations", "g", "getSendAt", "getSendAt$annotations", "h", "Ljava/lang/Integer;", "getReferer", "()Ljava/lang/Integer;", "getReferer$annotations", "i", "Ljava/lang/Long;", "getPrevId", "()Ljava/lang/Long;", "getPrevId$annotations", "j", "getMsgId", "getMsgId$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatLogForShare {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long chatId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long id;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int type;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final long authorId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String message;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final String attachment;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final long sendAt;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final Integer referer;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final Long prevId;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final long msgId;

    /* JADX INFO: compiled from: ChatLogForShare.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/repository/api/data/ChatLogForShare$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/ChatLogForShare;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<ChatLogForShare> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: ChatLogForShare.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/drawer/warehouse/repository/api/data/ChatLogForShare.$serializer", "LQy0/N;", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/ChatLogForShare;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/drawer/warehouse/repository/api/data/ChatLogForShare;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/drawer/warehouse/repository/api/data/ChatLogForShare;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<ChatLogForShare> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.drawer.warehouse.repository.api.data.ChatLogForShare", aVar, 10);
            j0.p("chatId", false);
            j0.p("logId", false);
            j0.p("type", false);
            j0.p("authorId", true);
            j0.p("message", true);
            j0.p("attachment", true);
            j0.p("sendAt", false);
            j0.p("referer", true);
            j0.p("prevId", true);
            j0.p("msgId", false);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ChatLogForShare deserialize(Decoder decoder) throws UnknownFieldException {
            int iE;
            Long l;
            Integer num;
            String str;
            int i;
            long j;
            long j2;
            String str2;
            long j3;
            long j4;
            long jD;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            int i2 = 9;
            if (cVarB.i()) {
                long jD2 = cVarB.d(serialDescriptor, 0);
                long jD3 = cVarB.d(serialDescriptor, 1);
                iE = cVarB.e(serialDescriptor, 2);
                long jD4 = cVarB.d(serialDescriptor, 3);
                String strH = cVarB.h(serialDescriptor, 4);
                String str3 = (String) cVarB.y(serialDescriptor, 5, Y0.a, (Object) null);
                long jD5 = cVarB.d(serialDescriptor, 6);
                i = 1023;
                num = (Integer) cVarB.y(serialDescriptor, 7, X.a, (Object) null);
                l = (Long) cVarB.y(serialDescriptor, 8, i0.a, (Object) null);
                str = str3;
                str2 = strH;
                j = jD5;
                j2 = jD3;
                j3 = jD2;
                j4 = jD4;
                jD = cVarB.d(serialDescriptor, 9);
            } else {
                long jD6 = 0;
                boolean z = true;
                iE = 0;
                Long l2 = null;
                Integer num2 = null;
                String strH2 = null;
                long jD7 = 0;
                long jD8 = 0;
                long jD9 = 0;
                long jD10 = 0;
                int i3 = 0;
                String str4 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z = false;
                            i2 = 9;
                            break;
                        case 0:
                            jD8 = cVarB.d(serialDescriptor, 0);
                            i3 |= 1;
                            i2 = 9;
                            break;
                        case 1:
                            jD7 = cVarB.d(serialDescriptor, 1);
                            i3 |= 2;
                            i2 = 9;
                            break;
                        case 2:
                            i3 |= 4;
                            iE = cVarB.e(serialDescriptor, 2);
                            break;
                        case 3:
                            jD9 = cVarB.d(serialDescriptor, 3);
                            i3 |= 8;
                            break;
                        case 4:
                            strH2 = cVarB.h(serialDescriptor, 4);
                            i3 |= 16;
                            break;
                        case 5:
                            str4 = (String) cVarB.y(serialDescriptor, 5, Y0.a, str4);
                            i3 |= 32;
                            break;
                        case 6:
                            jD6 = cVarB.d(serialDescriptor, 6);
                            i3 |= 64;
                            break;
                        case 7:
                            num2 = (Integer) cVarB.y(serialDescriptor, 7, X.a, num2);
                            i3 |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                            break;
                        case 8:
                            l2 = (Long) cVarB.y(serialDescriptor, 8, i0.a, l2);
                            i3 |= 256;
                            break;
                        case 9:
                            jD10 = cVarB.d(serialDescriptor, i2);
                            i3 |= 512;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                l = l2;
                num = num2;
                str = str4;
                i = i3;
                j = jD6;
                j2 = jD7;
                str2 = strH2;
                j3 = jD8;
                j4 = jD9;
                jD = jD10;
            }
            int i4 = iE;
            cVarB.c(serialDescriptor);
            return new ChatLogForShare(i, j3, j2, i4, j4, str2, str, j, num, l, jD, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, ChatLogForShare value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            ChatLogForShare.c(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?> kSerializer = i0.a;
            KSerializer<?> kSerializer2 = X.a;
            KSerializer<?> kSerializer3 = Y0.a;
            return new KSerializer[]{kSerializer, kSerializer, kSerializer2, kSerializer, kSerializer3, Ny0.a.u(kSerializer3), kSerializer, Ny0.a.u(kSerializer2), Ny0.a.u(kSerializer), kSerializer};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ ChatLogForShare(int i, long j, long j2, int i2, long j3, String str, String str2, long j4, Integer num, Long l, long j5, T0 t0) {
        if (583 != (i & 583)) {
            E0.b(i, 583, a.a.getDescriptor());
        }
        this.chatId = j;
        this.id = j2;
        this.type = i2;
        if ((i & 8) == 0) {
            this.authorId = 0L;
        } else {
            this.authorId = j3;
        }
        if ((i & 16) == 0) {
            this.message = "";
        } else {
            this.message = str;
        }
        if ((i & 32) == 0) {
            this.attachment = null;
        } else {
            this.attachment = str2;
        }
        this.sendAt = j4;
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.referer = null;
        } else {
            this.referer = num;
        }
        if ((i & 256) == 0) {
            this.prevId = null;
        } else {
            this.prevId = l;
        }
        this.msgId = j5;
    }

    @JvmStatic
    public static final /* synthetic */ void c(ChatLogForShare self, d output, SerialDescriptor serialDesc) {
        output.s(serialDesc, 0, self.chatId);
        output.s(serialDesc, 1, self.id);
        output.l(serialDesc, 2, self.type);
        if (output.o(serialDesc, 3) || self.authorId != 0) {
            output.s(serialDesc, 3, self.authorId);
        }
        if (output.o(serialDesc, 4) || !Intrinsics.e(self.message, "")) {
            output.n(serialDesc, 4, self.message);
        }
        if (output.o(serialDesc, 5) || self.attachment != null) {
            output.z(serialDesc, 5, Y0.a, self.attachment);
        }
        output.s(serialDesc, 6, self.sendAt);
        if (output.o(serialDesc, 7) || self.referer != null) {
            output.z(serialDesc, 7, X.a, self.referer);
        }
        if (output.o(serialDesc, 8) || self.prevId != null) {
            output.z(serialDesc, 8, i0.a, self.prevId);
        }
        output.s(serialDesc, 9, self.msgId);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAttachment() {
        return this.attachment;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatLogForShare)) {
            return false;
        }
        ChatLogForShare chatLogForShare = (ChatLogForShare) other;
        return this.chatId == chatLogForShare.chatId && this.id == chatLogForShare.id && this.type == chatLogForShare.type && this.authorId == chatLogForShare.authorId && Intrinsics.e(this.message, chatLogForShare.message) && Intrinsics.e(this.attachment, chatLogForShare.attachment) && this.sendAt == chatLogForShare.sendAt && Intrinsics.e(this.referer, chatLogForShare.referer) && Intrinsics.e(this.prevId, chatLogForShare.prevId) && this.msgId == chatLogForShare.msgId;
    }

    public int hashCode() {
        int iHashCode = ((((((((Long.hashCode(this.chatId) * 31) + Long.hashCode(this.id)) * 31) + Integer.hashCode(this.type)) * 31) + Long.hashCode(this.authorId)) * 31) + this.message.hashCode()) * 31;
        String str = this.attachment;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.sendAt)) * 31;
        Integer num = this.referer;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.prevId;
        return ((iHashCode3 + (l != null ? l.hashCode() : 0)) * 31) + Long.hashCode(this.msgId);
    }

    public String toString() {
        return "ChatLogForShare(chatId=" + this.chatId + ", id=" + this.id + ", type=" + this.type + ", authorId=" + this.authorId + ", message=" + this.message + ", attachment=" + this.attachment + ", sendAt=" + this.sendAt + ", referer=" + this.referer + ", prevId=" + this.prevId + ", msgId=" + this.msgId + ")";
    }
}
