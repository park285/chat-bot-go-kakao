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

/* JADX INFO: compiled from: DrawerForwardData.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u0000 92\u00020\u0001:\u0002\"9BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rBW\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\f\u0010\u0011J'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010#\u0012\u0004\b&\u0010'\u001a\u0004\b$\u0010%R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010#\u0012\u0004\b*\u0010'\u001a\u0004\b)\u0010%R \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010+\u0012\u0004\b,\u0010'\u001a\u0004\b(\u0010\u001dR \u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b-\u0010#\u0012\u0004\b/\u0010'\u001a\u0004\b.\u0010%R \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b0\u00101\u0012\u0004\b3\u0010'\u001a\u0004\b2\u0010\u001bR\"\u0010\n\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b4\u00101\u0012\u0004\b5\u0010'\u001a\u0004\b\"\u0010\u001bR \u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b6\u0010#\u0012\u0004\b8\u0010'\u001a\u0004\b7\u0010%¨\u0006:"}, d2 = {"Lcom/kakao/talk/drawer/model/DrawerChatLogForForward;", "", "", "chatId", "logId", "", "type", "authorId", "", "message", "attachment", "prevId", "<init>", "(JJIJLjava/lang/String;Ljava/lang/String;J)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IJJIJLjava/lang/String;Ljava/lang/String;JLQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "c", "(Lcom/kakao/talk/drawer/model/DrawerChatLogForForward;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getChatId", "()J", "getChatId$annotations", "()V", "b", "getLogId", "getLogId$annotations", "I", "getType$annotations", "d", "getAuthorId", "getAuthorId$annotations", "e", "Ljava/lang/String;", "getMessage", "getMessage$annotations", "f", "getAttachment$annotations", "g", "getPrevId", "getPrevId$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DrawerChatLogForForward {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long chatId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long logId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int type;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final long authorId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String message;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final String attachment;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final long prevId;

    /* JADX INFO: compiled from: DrawerForwardData.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/model/DrawerChatLogForForward$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/model/DrawerChatLogForForward;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<DrawerChatLogForForward> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: DrawerForwardData.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/drawer/model/DrawerChatLogForForward.$serializer", "LQy0/N;", "Lcom/kakao/talk/drawer/model/DrawerChatLogForForward;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/drawer/model/DrawerChatLogForForward;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/drawer/model/DrawerChatLogForForward;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<DrawerChatLogForForward> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.drawer.model.DrawerChatLogForForward", aVar, 7);
            j0.p("chatId", false);
            j0.p("logId", false);
            j0.p("type", false);
            j0.p("authorId", false);
            j0.p("message", false);
            j0.p("attachment", true);
            j0.p("prevId", false);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DrawerChatLogForForward deserialize(Decoder decoder) throws UnknownFieldException {
            int iE;
            String str;
            int i;
            long jD;
            long j;
            String str2;
            long j2;
            long j3;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            Py0.c cVarB = decoder.b(serialDescriptor);
            int i2 = 6;
            if (cVarB.i()) {
                long jD2 = cVarB.d(serialDescriptor, 0);
                long jD3 = cVarB.d(serialDescriptor, 1);
                iE = cVarB.e(serialDescriptor, 2);
                long jD4 = cVarB.d(serialDescriptor, 3);
                String strH = cVarB.h(serialDescriptor, 4);
                i = 127;
                str = (String) cVarB.y(serialDescriptor, 5, Y0.a, (Object) null);
                str2 = strH;
                jD = cVarB.d(serialDescriptor, 6);
                j = jD3;
                j2 = jD2;
                j3 = jD4;
            } else {
                long jD5 = 0;
                boolean z = true;
                iE = 0;
                String strH2 = null;
                long jD6 = 0;
                long jD7 = 0;
                long jD8 = 0;
                int i3 = 0;
                String str3 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z = false;
                            i2 = 6;
                            break;
                        case 0:
                            jD7 = cVarB.d(serialDescriptor, 0);
                            i3 |= 1;
                            i2 = 6;
                            break;
                        case 1:
                            jD6 = cVarB.d(serialDescriptor, 1);
                            i3 |= 2;
                            break;
                        case 2:
                            iE = cVarB.e(serialDescriptor, 2);
                            i3 |= 4;
                            break;
                        case 3:
                            jD8 = cVarB.d(serialDescriptor, 3);
                            i3 |= 8;
                            break;
                        case 4:
                            strH2 = cVarB.h(serialDescriptor, 4);
                            i3 |= 16;
                            break;
                        case 5:
                            str3 = (String) cVarB.y(serialDescriptor, 5, Y0.a, str3);
                            i3 |= 32;
                            break;
                        case 6:
                            jD5 = cVarB.d(serialDescriptor, i2);
                            i3 |= 64;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                str = str3;
                i = i3;
                jD = jD5;
                j = jD6;
                str2 = strH2;
                j2 = jD7;
                j3 = jD8;
            }
            int i4 = iE;
            cVarB.c(serialDescriptor);
            return new DrawerChatLogForForward(i, j2, j, i4, j3, str2, str, jD, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, DrawerChatLogForForward value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            DrawerChatLogForForward.c(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?> kSerializer = Y0.a;
            KSerializer<?> kSerializerU = Ny0.a.u(kSerializer);
            i0 i0Var = i0.a;
            return new KSerializer[]{i0Var, i0Var, X.a, i0Var, kSerializer, kSerializerU, i0Var};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ DrawerChatLogForForward(int i, long j, long j2, int i2, long j3, String str, String str2, long j4, T0 t0) {
        if (95 != (i & 95)) {
            E0.b(i, 95, a.a.getDescriptor());
        }
        this.chatId = j;
        this.logId = j2;
        this.type = i2;
        this.authorId = j3;
        this.message = str;
        if ((i & 32) == 0) {
            this.attachment = null;
        } else {
            this.attachment = str2;
        }
        this.prevId = j4;
    }

    @JvmStatic
    public static final /* synthetic */ void c(DrawerChatLogForForward self, d output, SerialDescriptor serialDesc) {
        output.s(serialDesc, 0, self.chatId);
        output.s(serialDesc, 1, self.logId);
        output.l(serialDesc, 2, self.type);
        output.s(serialDesc, 3, self.authorId);
        output.n(serialDesc, 4, self.message);
        if (output.o(serialDesc, 5) || self.attachment != null) {
            output.z(serialDesc, 5, Y0.a, self.attachment);
        }
        output.s(serialDesc, 6, self.prevId);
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
        if (!(other instanceof DrawerChatLogForForward)) {
            return false;
        }
        DrawerChatLogForForward drawerChatLogForForward = (DrawerChatLogForForward) other;
        return this.chatId == drawerChatLogForForward.chatId && this.logId == drawerChatLogForForward.logId && this.type == drawerChatLogForForward.type && this.authorId == drawerChatLogForForward.authorId && Intrinsics.e(this.message, drawerChatLogForForward.message) && Intrinsics.e(this.attachment, drawerChatLogForForward.attachment) && this.prevId == drawerChatLogForForward.prevId;
    }

    public int hashCode() {
        int iHashCode = ((((((((Long.hashCode(this.chatId) * 31) + Long.hashCode(this.logId)) * 31) + Integer.hashCode(this.type)) * 31) + Long.hashCode(this.authorId)) * 31) + this.message.hashCode()) * 31;
        String str = this.attachment;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.prevId);
    }

    public String toString() {
        return "DrawerChatLogForForward(chatId=" + this.chatId + ", logId=" + this.logId + ", type=" + this.type + ", authorId=" + this.authorId + ", message=" + this.message + ", attachment=" + this.attachment + ", prevId=" + this.prevId + ")";
    }

    public DrawerChatLogForForward(long j, long j2, int i, long j3, String str, String str2, long j4) {
        Intrinsics.j(str, "message");
        this.chatId = j;
        this.logId = j2;
        this.type = i;
        this.authorId = j3;
        this.message = str;
        this.attachment = str2;
        this.prevId = j4;
    }
}
