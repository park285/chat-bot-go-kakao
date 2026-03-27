package com.kakao.talk.chatbot.model;

import My0.o;
import My0.p;
import Py0.c;
import Py0.d;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.Y0;
import Qy0.f;
import Qy0.i0;
import com.kakao.talk.chatbot.model.AiChatBotUtterance;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: AiChatBotRecommendedUtterenace.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u0000 22\u00020\u0001:\u0002#2B7\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fBE\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000b\u0010\u0010J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\u00192\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010$\u0012\u0004\b&\u0010'\u001a\u0004\b%\u0010\u001fR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010)\u0012\u0004\b+\u0010'\u001a\u0004\b(\u0010*R(\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010,\u0012\u0004\b/\u0010'\u001a\u0004\b-\u0010.R\u001a\u0010\n\u001a\u00020\t8\u0002X\u0083\u0004¢\u0006\f\n\u0004\b-\u00100\u0012\u0004\b1\u0010'¨\u00063"}, d2 = {"Lcom/kakao/talk/chatbot/model/AiChatBotUtterances;", "", "", "ttl", "", "channelId", "", "Lcom/kakao/talk/chatbot/model/AiChatBotUtterance;", "utterances", "", "result", "<init>", "(IJLjava/util/List;Ljava/lang/String;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IIJLjava/util/List;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "f", "(Lcom/kakao/talk/chatbot/model/AiChatBotUtterances;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "e", "()Z", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "c", "getTtl$annotations", "()V", "b", "J", "()J", "getChannelId$annotations", "Ljava/util/List;", "d", "()Ljava/util/List;", "getUtterances$annotations", "Ljava/lang/String;", "getResult$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AiChatBotUtterances {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int e = 8;

    @JvmField
    public static final KSerializer<Object>[] f = {null, null, new f<>(AiChatBotUtterance.a.a), null};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int ttl;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long channelId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final List<AiChatBotUtterance> utterances;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String result;

    /* JADX INFO: compiled from: AiChatBotRecommendedUtterenace.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/chatbot/model/AiChatBotUtterances$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/chatbot/model/AiChatBotUtterances;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<AiChatBotUtterances> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: AiChatBotRecommendedUtterenace.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/chatbot/model/AiChatBotUtterances.$serializer", "LQy0/N;", "Lcom/kakao/talk/chatbot/model/AiChatBotUtterances;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/chatbot/model/AiChatBotUtterances;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/chatbot/model/AiChatBotUtterances;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<AiChatBotUtterances> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.chatbot.model.AiChatBotUtterances", aVar, 4);
            j0.p("ttl", true);
            j0.p("channelId", true);
            j0.p("utterances", true);
            j0.p("result", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final AiChatBotUtterances deserialize(Decoder decoder) throws UnknownFieldException {
            int iE;
            int i;
            long j;
            List list;
            String strH;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = AiChatBotUtterances.f;
            if (cVarB.i()) {
                iE = cVarB.e(serialDescriptor, 0);
                long jD = cVarB.d(serialDescriptor, 1);
                list = (List) cVarB.y(serialDescriptor, 2, cVarArr[2], (Object) null);
                strH = cVarB.h(serialDescriptor, 3);
                i = 15;
                j = jD;
            } else {
                long jD2 = 0;
                boolean z = true;
                iE = 0;
                List list2 = null;
                String strH2 = null;
                int i2 = 0;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        iE = cVarB.e(serialDescriptor, 0);
                        i2 |= 1;
                    } else if (iU == 1) {
                        jD2 = cVarB.d(serialDescriptor, 1);
                        i2 |= 2;
                    } else if (iU == 2) {
                        list2 = (List) cVarB.y(serialDescriptor, 2, cVarArr[2], list2);
                        i2 |= 4;
                    } else {
                        if (iU != 3) {
                            throw new UnknownFieldException(iU);
                        }
                        strH2 = cVarB.h(serialDescriptor, 3);
                        i2 |= 8;
                    }
                }
                i = i2;
                j = jD2;
                list = list2;
                strH = strH2;
            }
            int i3 = iE;
            cVarB.c(serialDescriptor);
            return new AiChatBotUtterances(i, i3, j, list, strH, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, AiChatBotUtterances value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            AiChatBotUtterances.f(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{X.a, i0.a, Ny0.a.u(AiChatBotUtterances.f[2]), Y0.a};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public AiChatBotUtterances() {
        this(0, 0L, (List) null, (String) null, 15, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void f(AiChatBotUtterances self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = f;
        if (output.o(serialDesc, 0) || self.ttl != 60) {
            output.l(serialDesc, 0, self.ttl);
        }
        if (output.o(serialDesc, 1) || self.channelId != 0) {
            output.s(serialDesc, 1, self.channelId);
        }
        if (output.o(serialDesc, 2) || self.utterances != null) {
            output.z(serialDesc, 2, pVarArr[2], self.utterances);
        }
        if (!output.o(serialDesc, 3) && Intrinsics.e(self.result, "FAIL")) {
            return;
        }
        output.n(serialDesc, 3, self.result);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getChannelId() {
        return this.channelId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getTtl() {
        return this.ttl;
    }

    public final List<AiChatBotUtterance> d() {
        return this.utterances;
    }

    public final boolean e() {
        return Intrinsics.e(this.result, "OK");
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiChatBotUtterances)) {
            return false;
        }
        AiChatBotUtterances aiChatBotUtterances = (AiChatBotUtterances) other;
        return this.ttl == aiChatBotUtterances.ttl && this.channelId == aiChatBotUtterances.channelId && Intrinsics.e(this.utterances, aiChatBotUtterances.utterances) && Intrinsics.e(this.result, aiChatBotUtterances.result);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.ttl) * 31) + Long.hashCode(this.channelId)) * 31;
        List<AiChatBotUtterance> list = this.utterances;
        return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.result.hashCode();
    }

    public String toString() {
        return "AiChatBotUtterances(ttl=" + this.ttl + ", channelId=" + this.channelId + ", utterances=" + this.utterances + ", result=" + this.result + ")";
    }

    public /* synthetic */ AiChatBotUtterances(int i, int i2, long j, List list, String str, T0 t0) {
        this.ttl = (i & 1) == 0 ? 60 : i2;
        if ((i & 2) == 0) {
            this.channelId = 0L;
        } else {
            this.channelId = j;
        }
        if ((i & 4) == 0) {
            this.utterances = null;
        } else {
            this.utterances = list;
        }
        if ((i & 8) == 0) {
            this.result = "FAIL";
        } else {
            this.result = str;
        }
    }

    public AiChatBotUtterances(int i, long j, List<AiChatBotUtterance> list, String str) {
        Intrinsics.j(str, "result");
        this.ttl = i;
        this.channelId = j;
        this.utterances = list;
        this.result = str;
    }

    public /* synthetic */ AiChatBotUtterances(int i, long j, List list, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 60 : i, (i2 & 2) != 0 ? 0L : j, (i2 & 4) != 0 ? null : list, (i2 & 8) != 0 ? "FAIL" : str);
    }
}
