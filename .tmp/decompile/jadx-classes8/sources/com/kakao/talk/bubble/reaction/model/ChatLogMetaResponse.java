package com.kakao.talk.bubble.reaction.model;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.f;
import Qy0.i;
import com.kakao.talk.bubble.reaction.LogMeta;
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

/* JADX INFO: compiled from: ChatLogMetaResponse.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002\u001e+B;\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b\"\u0010#\u001a\u0004\b \u0010!R \u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010$\u0012\u0004\b&\u0010#\u001a\u0004\b%\u0010\u001aR \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010'\u0012\u0004\b*\u0010#\u001a\u0004\b(\u0010)¨\u0006,"}, d2 = {"Lcom/kakao/talk/bubble/reaction/model/ChatLogMetaResponse;", "", "", "seen0", "", "Lcom/kakao/talk/bubble/reaction/LogMeta;", "list", "size", "", "isLast", "LQy0/T0;", "serializationConstructorMarker", "<init>", "(ILjava/util/List;IZLQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "e", "(Lcom/kakao/talk/bubble/reaction/model/ChatLogMetaResponse;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "getList$annotations", "()V", "I", "c", "getSize$annotations", "Z", "d", "()Z", "isLast$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatLogMetaResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int d = 8;

    @JvmField
    public static final KSerializer<Object>[] e = {new f<>(LogMeta.a.a), null, null};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final List<LogMeta> list;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int size;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isLast;

    /* JADX INFO: compiled from: ChatLogMetaResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/reaction/model/ChatLogMetaResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/reaction/model/ChatLogMetaResponse;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<ChatLogMetaResponse> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: ChatLogMetaResponse.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/reaction/model/ChatLogMetaResponse.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/reaction/model/ChatLogMetaResponse;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/reaction/model/ChatLogMetaResponse;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/reaction/model/ChatLogMetaResponse;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<ChatLogMetaResponse> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.reaction.model.ChatLogMetaResponse", aVar, 3);
            j0.p("content", false);
            j0.p("size", false);
            j0.p("last", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ChatLogMetaResponse deserialize(Decoder decoder) throws UnknownFieldException {
            int iE;
            boolean zC;
            int i;
            List list;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = ChatLogMetaResponse.e;
            if (cVarB.i()) {
                List list2 = (List) cVarB.s(serialDescriptor, 0, cVarArr[0], (Object) null);
                iE = cVarB.e(serialDescriptor, 1);
                list = list2;
                zC = cVarB.C(serialDescriptor, 2);
                i = 7;
            } else {
                boolean z = true;
                iE = 0;
                int i2 = 0;
                List list3 = null;
                boolean zC2 = false;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        list3 = (List) cVarB.s(serialDescriptor, 0, cVarArr[0], list3);
                        i2 |= 1;
                    } else if (iU == 1) {
                        iE = cVarB.e(serialDescriptor, 1);
                        i2 |= 2;
                    } else {
                        if (iU != 2) {
                            throw new UnknownFieldException(iU);
                        }
                        zC2 = cVarB.C(serialDescriptor, 2);
                        i2 |= 4;
                    }
                }
                zC = zC2;
                i = i2;
                list = list3;
            }
            int i3 = iE;
            cVarB.c(serialDescriptor);
            return new ChatLogMetaResponse(i, list, i3, zC, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, ChatLogMetaResponse value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            ChatLogMetaResponse.e(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{ChatLogMetaResponse.e[0], X.a, i.a};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ ChatLogMetaResponse(int i, List list, int i2, boolean z, T0 t0) {
        if (3 != (i & 3)) {
            E0.b(i, 3, a.a.getDescriptor());
        }
        this.list = list;
        this.size = i2;
        if ((i & 4) == 0) {
            this.isLast = false;
        } else {
            this.isLast = z;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void e(ChatLogMetaResponse self, d output, SerialDescriptor serialDesc) {
        output.B(serialDesc, 0, e[0], self.list);
        output.l(serialDesc, 1, self.size);
        if (output.o(serialDesc, 2) || self.isLast) {
            output.m(serialDesc, 2, self.isLast);
        }
    }

    public final List<LogMeta> b() {
        return this.list;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getIsLast() {
        return this.isLast;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatLogMetaResponse)) {
            return false;
        }
        ChatLogMetaResponse chatLogMetaResponse = (ChatLogMetaResponse) other;
        return Intrinsics.e(this.list, chatLogMetaResponse.list) && this.size == chatLogMetaResponse.size && this.isLast == chatLogMetaResponse.isLast;
    }

    public int hashCode() {
        return (((this.list.hashCode() * 31) + Integer.hashCode(this.size)) * 31) + Boolean.hashCode(this.isLast);
    }

    public String toString() {
        return "ChatLogMetaResponse(list=" + this.list + ", size=" + this.size + ", isLast=" + this.isLast + ")";
    }
}
