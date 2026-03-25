package com.kakao.talk.bubble.reaction;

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
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: LogMeta.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0087\b\u0018\u0000 72\u00020\u0001:\u0002$7BM\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rBW\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\f\u0010\u0011J'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\u001a2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010%\u0012\u0004\b(\u0010)\u001a\u0004\b&\u0010'R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010%\u0012\u0004\b+\u0010)\u001a\u0004\b$\u0010'R \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b,\u0010%\u0012\u0004\b.\u0010)\u001a\u0004\b-\u0010'R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b-\u0010/\u0012\u0004\b1\u0010)\u001a\u0004\b0\u0010 R \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u00102\u0012\u0004\b3\u0010)\u001a\u0004\b*\u0010\u001eR \u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b4\u0010%\u0012\u0004\b5\u0010)\u001a\u0004\b4\u0010'R\"\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b0\u00102\u0012\u0004\b6\u0010)\u001a\u0004\b,\u0010\u001e¨\u00068"}, d2 = {"Lcom/kakao/talk/bubble/reaction/LogMeta;", "", "", "logId", "chatId", "linkId", "", "type", "", "content", "revision", "extra", "<init>", "(JJJILjava/lang/String;JLjava/lang/String;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IJJJILjava/lang/String;JLjava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "i", "(Lcom/kakao/talk/bubble/reaction/LogMeta;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "h", "()Z", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "e", "()J", "getLogId$annotations", "()V", "b", "getChatId$annotations", "c", "d", "getLinkId$annotations", "I", "g", "getType$annotations", "Ljava/lang/String;", "getContent$annotations", "f", "getRevision$annotations", "getExtra$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LogMeta {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long logId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long chatId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final long linkId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final int type;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String content;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final long revision;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final String extra;

    /* JADX INFO: compiled from: LogMeta.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/reaction/LogMeta$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/reaction/LogMeta;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<LogMeta> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: LogMeta.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/reaction/LogMeta.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/reaction/LogMeta;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/reaction/LogMeta;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/reaction/LogMeta;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<LogMeta> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.reaction.LogMeta", aVar, 7);
            j0.p("logId", true);
            j0.p("chatId", true);
            j0.p("linkId", true);
            j0.p("type", true);
            j0.p("content", false);
            j0.p("revision", true);
            j0.p("extra", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final LogMeta deserialize(Decoder decoder) throws UnknownFieldException {
            int iE;
            int i;
            long j;
            long j2;
            String str;
            String str2;
            long j3;
            long j4;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            if (cVarB.i()) {
                long jD = cVarB.d(serialDescriptor, 0);
                long jD2 = cVarB.d(serialDescriptor, 1);
                long jD3 = cVarB.d(serialDescriptor, 2);
                iE = cVarB.e(serialDescriptor, 3);
                String strH = cVarB.h(serialDescriptor, 4);
                long jD4 = cVarB.d(serialDescriptor, 5);
                str = (String) cVarB.y(serialDescriptor, 6, Y0.a, (Object) null);
                i = 127;
                str2 = strH;
                j = jD4;
                j2 = jD2;
                j3 = jD;
                j4 = jD3;
            } else {
                long jD5 = 0;
                boolean z = true;
                iE = 0;
                String str3 = null;
                String strH2 = null;
                long jD6 = 0;
                long jD7 = 0;
                long jD8 = 0;
                int i2 = 0;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z = false;
                            continue;
                        case 0:
                            jD7 = cVarB.d(serialDescriptor, 0);
                            i2 |= 1;
                            continue;
                        case 1:
                            jD6 = cVarB.d(serialDescriptor, 1);
                            i2 |= 2;
                            break;
                        case 2:
                            jD8 = cVarB.d(serialDescriptor, 2);
                            i2 |= 4;
                            break;
                        case 3:
                            iE = cVarB.e(serialDescriptor, 3);
                            i2 |= 8;
                            break;
                        case 4:
                            strH2 = cVarB.h(serialDescriptor, 4);
                            i2 |= 16;
                            break;
                        case 5:
                            jD5 = cVarB.d(serialDescriptor, 5);
                            i2 |= 32;
                            break;
                        case 6:
                            str3 = (String) cVarB.y(serialDescriptor, 6, Y0.a, str3);
                            i2 |= 64;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                i = i2;
                j = jD5;
                j2 = jD6;
                str = str3;
                str2 = strH2;
                j3 = jD7;
                j4 = jD8;
            }
            int i3 = iE;
            cVarB.c(serialDescriptor);
            return new LogMeta(i, j3, j2, j4, i3, str2, j, str, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, LogMeta value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            LogMeta.i(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?> kSerializer = Y0.a;
            KSerializer<?> kSerializerU = Ny0.a.u(kSerializer);
            i0 i0Var = i0.a;
            return new KSerializer[]{i0Var, i0Var, i0Var, X.a, kSerializer, i0Var, kSerializerU};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ LogMeta(int i, long j, long j2, long j3, int i2, String str, long j4, String str2, T0 t0) {
        if (16 != (i & 16)) {
            E0.b(i, 16, a.a.getDescriptor());
        }
        if ((i & 1) == 0) {
            this.logId = 0L;
        } else {
            this.logId = j;
        }
        if ((i & 2) == 0) {
            this.chatId = 0L;
        } else {
            this.chatId = j2;
        }
        if ((i & 4) == 0) {
            this.linkId = 0L;
        } else {
            this.linkId = j3;
        }
        if ((i & 8) == 0) {
            this.type = 0;
        } else {
            this.type = i2;
        }
        this.content = str;
        if ((i & 32) == 0) {
            this.revision = 0L;
        } else {
            this.revision = j4;
        }
        if ((i & 64) == 0) {
            this.extra = null;
        } else {
            this.extra = str2;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void i(LogMeta self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.logId != 0) {
            output.s(serialDesc, 0, self.logId);
        }
        if (output.o(serialDesc, 1) || self.chatId != 0) {
            output.s(serialDesc, 1, self.chatId);
        }
        if (output.o(serialDesc, 2) || self.linkId != 0) {
            output.s(serialDesc, 2, self.linkId);
        }
        if (output.o(serialDesc, 3) || self.type != 0) {
            output.l(serialDesc, 3, self.type);
        }
        output.n(serialDesc, 4, self.content);
        if (output.o(serialDesc, 5) || self.revision != 0) {
            output.s(serialDesc, 5, self.revision);
        }
        if (!output.o(serialDesc, 6) && self.extra == null) {
            return;
        }
        output.z(serialDesc, 6, Y0.a, self.extra);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getChatId() {
        return this.chatId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getExtra() {
        return this.extra;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getLinkId() {
        return this.linkId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getLogId() {
        return this.logId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LogMeta)) {
            return false;
        }
        LogMeta logMeta = (LogMeta) other;
        return this.logId == logMeta.logId && this.chatId == logMeta.chatId && this.linkId == logMeta.linkId && this.type == logMeta.type && Intrinsics.e(this.content, logMeta.content) && this.revision == logMeta.revision && Intrinsics.e(this.extra, logMeta.extra);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getRevision() {
        return this.revision;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getType() {
        return this.type;
    }

    public final boolean h() {
        String str;
        return this.chatId > 0 && this.logId > 0 && this.revision > 0 && (str = this.content) != null && !StringsKt__StringsKt.z0(str);
    }

    public int hashCode() {
        int iHashCode = ((((((((((Long.hashCode(this.logId) * 31) + Long.hashCode(this.chatId)) * 31) + Long.hashCode(this.linkId)) * 31) + Integer.hashCode(this.type)) * 31) + this.content.hashCode()) * 31) + Long.hashCode(this.revision)) * 31;
        String str = this.extra;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "LogMeta(logId=" + this.logId + ", chatId=" + this.chatId + ", linkId=" + this.linkId + ", type=" + this.type + ", content=" + this.content + ", revision=" + this.revision + ", extra=" + this.extra + ")";
    }

    public LogMeta(long j, long j2, long j3, int i, String str, long j4, String str2) {
        Intrinsics.j(str, "content");
        this.logId = j;
        this.chatId = j2;
        this.linkId = j3;
        this.type = i;
        this.content = str;
        this.revision = j4;
        this.extra = str2;
    }
}
