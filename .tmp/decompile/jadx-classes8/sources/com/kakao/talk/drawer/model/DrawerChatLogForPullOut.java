package com.kakao.talk.drawer.model;

import My0.o;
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

/* JADX INFO: compiled from: DrawerPullOutData.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b!\b\u0087\b\u0018\u0000 A2\u00020\u0001:\u0002$ABq\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010%\u0012\u0004\b&\u0010'\u001a\u0004\b$\u0010\u001dR \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010)\u0012\u0004\b+\u0010'\u001a\u0004\b(\u0010*R \u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b,\u0010)\u0012\u0004\b-\u0010'\u001a\u0004\b,\u0010*R \u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b.\u0010)\u0012\u0004\b/\u0010'\u001a\u0004\b.\u0010*R \u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b0\u0010%\u0012\u0004\b1\u0010'\u001a\u0004\b0\u0010\u001dR \u0010\u000b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b2\u0010)\u0012\u0004\b4\u0010'\u001a\u0004\b3\u0010*R \u0010\f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b5\u0010)\u0012\u0004\b6\u0010'\u001a\u0004\b2\u0010*R\"\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u00107\u0012\u0004\b:\u0010'\u001a\u0004\b8\u00109R \u0010\u000e\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b;\u0010)\u0012\u0004\b=\u0010'\u001a\u0004\b<\u0010*R \u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b>\u0010?\u0012\u0004\b@\u0010'\u001a\u0004\b5\u0010\u001f¨\u0006B"}, d2 = {"Lcom/kakao/talk/drawer/model/DrawerChatLogForPullOut;", "", "", "seen0", "", "attachment", "", "authorId", "chatId", "logId", "message", "msgId", "prevId", "referer", "sendAt", "type", "LQy0/T0;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;JJJLjava/lang/String;JJLjava/lang/Integer;JILQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "h", "(Lcom/kakao/talk/drawer/model/DrawerChatLogForPullOut;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getAttachment$annotations", "()V", "b", "J", "()J", "getAuthorId$annotations", "c", "getChatId$annotations", "d", "getLogId$annotations", "e", "getMessage$annotations", "f", "getMsgId", "getMsgId$annotations", "g", "getPrevId$annotations", "Ljava/lang/Integer;", "getReferer", "()Ljava/lang/Integer;", "getReferer$annotations", "i", "getSendAt", "getSendAt$annotations", "j", "I", "getType$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DrawerChatLogForPullOut {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String attachment;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long authorId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final long chatId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final long logId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String message;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final long msgId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final long prevId;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final Integer referer;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final long sendAt;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final int type;

    /* JADX INFO: compiled from: DrawerPullOutData.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/model/DrawerChatLogForPullOut$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/model/DrawerChatLogForPullOut;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<DrawerChatLogForPullOut> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: DrawerPullOutData.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/drawer/model/DrawerChatLogForPullOut.$serializer", "LQy0/N;", "Lcom/kakao/talk/drawer/model/DrawerChatLogForPullOut;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/drawer/model/DrawerChatLogForPullOut;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/drawer/model/DrawerChatLogForPullOut;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<DrawerChatLogForPullOut> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.drawer.model.DrawerChatLogForPullOut", aVar, 10);
            j0.p("attachment", true);
            j0.p("authorId", false);
            j0.p("chatId", false);
            j0.p("logId", false);
            j0.p("message", false);
            j0.p("msgId", false);
            j0.p("prevId", false);
            j0.p("referer", true);
            j0.p("sendAt", false);
            j0.p("type", false);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DrawerChatLogForPullOut deserialize(Decoder decoder) throws UnknownFieldException {
            int iE;
            String str;
            Integer num;
            int i;
            long j;
            long j2;
            long j3;
            String str2;
            long j4;
            long j5;
            long j6;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            Py0.c cVarB = decoder.b(serialDescriptor);
            int i2 = 7;
            int i3 = 6;
            if (cVarB.i()) {
                String str3 = (String) cVarB.y(serialDescriptor, 0, Y0.a, (Object) null);
                long jD = cVarB.d(serialDescriptor, 1);
                long jD2 = cVarB.d(serialDescriptor, 2);
                long jD3 = cVarB.d(serialDescriptor, 3);
                String strH = cVarB.h(serialDescriptor, 4);
                long jD4 = cVarB.d(serialDescriptor, 5);
                long jD5 = cVarB.d(serialDescriptor, 6);
                Integer num2 = (Integer) cVarB.y(serialDescriptor, 7, X.a, (Object) null);
                long jD6 = cVarB.d(serialDescriptor, 8);
                str = str3;
                num = num2;
                iE = cVarB.e(serialDescriptor, 9);
                j = jD5;
                str2 = strH;
                i = 1023;
                j2 = jD4;
                j3 = jD;
                j4 = jD2;
                j5 = jD3;
                j6 = jD6;
            } else {
                int i4 = 9;
                long jD7 = 0;
                boolean z = true;
                int iE2 = 0;
                String str4 = null;
                String strH2 = null;
                long jD8 = 0;
                long jD9 = 0;
                long jD10 = 0;
                long jD11 = 0;
                long jD12 = 0;
                int i5 = 0;
                Integer num3 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z = false;
                            i2 = 7;
                            i3 = 6;
                            break;
                        case 0:
                            str4 = (String) cVarB.y(serialDescriptor, 0, Y0.a, str4);
                            i5 |= 1;
                            i4 = 9;
                            i2 = 7;
                            i3 = 6;
                            break;
                        case 1:
                            jD9 = cVarB.d(serialDescriptor, 1);
                            i5 |= 2;
                            break;
                        case 2:
                            jD10 = cVarB.d(serialDescriptor, 2);
                            i5 |= 4;
                            break;
                        case 3:
                            jD11 = cVarB.d(serialDescriptor, 3);
                            i5 |= 8;
                            break;
                        case 4:
                            strH2 = cVarB.h(serialDescriptor, 4);
                            i5 |= 16;
                            break;
                        case 5:
                            jD8 = cVarB.d(serialDescriptor, 5);
                            i5 |= 32;
                            break;
                        case 6:
                            jD7 = cVarB.d(serialDescriptor, i3);
                            i5 |= 64;
                            break;
                        case 7:
                            num3 = (Integer) cVarB.y(serialDescriptor, i2, X.a, num3);
                            i5 |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                            break;
                        case 8:
                            jD12 = cVarB.d(serialDescriptor, 8);
                            i5 |= 256;
                            break;
                        case 9:
                            iE2 = cVarB.e(serialDescriptor, i4);
                            i5 |= 512;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                iE = iE2;
                str = str4;
                num = num3;
                i = i5;
                j = jD7;
                j2 = jD8;
                j3 = jD9;
                str2 = strH2;
                j4 = jD10;
                j5 = jD11;
                j6 = jD12;
            }
            cVarB.c(serialDescriptor);
            return new DrawerChatLogForPullOut(i, str, j3, j4, j5, str2, j2, j, num, j6, iE, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, DrawerChatLogForPullOut value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            DrawerChatLogForPullOut.h(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?> kSerializer = Y0.a;
            KSerializer<?> kSerializerU = Ny0.a.u(kSerializer);
            KSerializer<?> kSerializer2 = X.a;
            KSerializer<?> kSerializerU2 = Ny0.a.u(kSerializer2);
            i0 i0Var = i0.a;
            return new KSerializer[]{kSerializerU, i0Var, i0Var, i0Var, kSerializer, i0Var, i0Var, kSerializerU2, i0Var, kSerializer2};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ DrawerChatLogForPullOut(int i, String str, long j, long j2, long j3, String str2, long j4, long j5, Integer num, long j6, int i2, T0 t0) {
        if (894 != (i & 894)) {
            E0.b(i, 894, a.a.getDescriptor());
        }
        if ((i & 1) == 0) {
            this.attachment = null;
        } else {
            this.attachment = str;
        }
        this.authorId = j;
        this.chatId = j2;
        this.logId = j3;
        this.message = str2;
        this.msgId = j4;
        this.prevId = j5;
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.referer = null;
        } else {
            this.referer = num;
        }
        this.sendAt = j6;
        this.type = i2;
    }

    @JvmStatic
    public static final /* synthetic */ void h(DrawerChatLogForPullOut self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.attachment != null) {
            output.z(serialDesc, 0, Y0.a, self.attachment);
        }
        output.s(serialDesc, 1, self.authorId);
        output.s(serialDesc, 2, self.chatId);
        output.s(serialDesc, 3, self.logId);
        output.n(serialDesc, 4, self.message);
        output.s(serialDesc, 5, self.msgId);
        output.s(serialDesc, 6, self.prevId);
        if (output.o(serialDesc, 7) || self.referer != null) {
            output.z(serialDesc, 7, X.a, self.referer);
        }
        output.s(serialDesc, 8, self.sendAt);
        output.l(serialDesc, 9, self.type);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAttachment() {
        return this.attachment;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getAuthorId() {
        return this.authorId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getChatId() {
        return this.chatId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getLogId() {
        return this.logId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DrawerChatLogForPullOut)) {
            return false;
        }
        DrawerChatLogForPullOut drawerChatLogForPullOut = (DrawerChatLogForPullOut) other;
        return Intrinsics.e(this.attachment, drawerChatLogForPullOut.attachment) && this.authorId == drawerChatLogForPullOut.authorId && this.chatId == drawerChatLogForPullOut.chatId && this.logId == drawerChatLogForPullOut.logId && Intrinsics.e(this.message, drawerChatLogForPullOut.message) && this.msgId == drawerChatLogForPullOut.msgId && this.prevId == drawerChatLogForPullOut.prevId && Intrinsics.e(this.referer, drawerChatLogForPullOut.referer) && this.sendAt == drawerChatLogForPullOut.sendAt && this.type == drawerChatLogForPullOut.type;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getPrevId() {
        return this.prevId;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.attachment;
        int iHashCode = (((((((((((((str == null ? 0 : str.hashCode()) * 31) + Long.hashCode(this.authorId)) * 31) + Long.hashCode(this.chatId)) * 31) + Long.hashCode(this.logId)) * 31) + this.message.hashCode()) * 31) + Long.hashCode(this.msgId)) * 31) + Long.hashCode(this.prevId)) * 31;
        Integer num = this.referer;
        return ((((iHashCode + (num != null ? num.hashCode() : 0)) * 31) + Long.hashCode(this.sendAt)) * 31) + Integer.hashCode(this.type);
    }

    public String toString() {
        return "DrawerChatLogForPullOut(attachment=" + this.attachment + ", authorId=" + this.authorId + ", chatId=" + this.chatId + ", logId=" + this.logId + ", message=" + this.message + ", msgId=" + this.msgId + ", prevId=" + this.prevId + ", referer=" + this.referer + ", sendAt=" + this.sendAt + ", type=" + this.type + ")";
    }
}
