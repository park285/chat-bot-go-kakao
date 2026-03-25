package com.kakao.talk.drawer.warehouse.repository.api.request;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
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

/* JADX INFO: compiled from: PrivateKeyInfo.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 $2\u00020\u0001:\u0002\u0014$B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u0016\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010\u0016\u0012\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001c\u0010\u0018R \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u0016\u0012\u0004\b \u0010\u001a\u001a\u0004\b\u001f\u0010\u0018R \u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010\u0016\u0012\u0004\b#\u0010\u001a\u001a\u0004\b\"\u0010\u0018¨\u0006%"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/repository/api/request/PrivateKeyInfo;", "", "", "userId", "encPrivateKey", "encSymmetricKey", "exchangePublicKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "a", "(Lcom/kakao/talk/drawer/warehouse/repository/api/request/PrivateKeyInfo;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "Ljava/lang/String;", "getUserId", "()Ljava/lang/String;", "getUserId$annotations", "()V", "b", "getEncPrivateKey", "getEncPrivateKey$annotations", "c", "getEncSymmetricKey", "getEncSymmetricKey$annotations", "d", "getExchangePublicKey", "getExchangePublicKey$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PrivateKeyInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int e = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String userId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String encPrivateKey;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String encSymmetricKey;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String exchangePublicKey;

    /* JADX INFO: compiled from: PrivateKeyInfo.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/repository/api/request/PrivateKeyInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/warehouse/repository/api/request/PrivateKeyInfo;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PrivateKeyInfo> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PrivateKeyInfo.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/drawer/warehouse/repository/api/request/PrivateKeyInfo.$serializer", "LQy0/N;", "Lcom/kakao/talk/drawer/warehouse/repository/api/request/PrivateKeyInfo;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/drawer/warehouse/repository/api/request/PrivateKeyInfo;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/drawer/warehouse/repository/api/request/PrivateKeyInfo;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<PrivateKeyInfo> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.drawer.warehouse.repository.api.request.PrivateKeyInfo", aVar, 4);
            j0.p("userId", false);
            j0.p("encPrivateKey", false);
            j0.p("encSymmetricKey", false);
            j0.p("exchangePublicKey", false);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PrivateKeyInfo deserialize(Decoder decoder) throws UnknownFieldException {
            String strH;
            String strH2;
            String str;
            String str2;
            int i;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            if (cVarB.i()) {
                strH = cVarB.h(serialDescriptor, 0);
                String strH3 = cVarB.h(serialDescriptor, 1);
                String strH4 = cVarB.h(serialDescriptor, 2);
                strH2 = cVarB.h(serialDescriptor, 3);
                str = strH4;
                str2 = strH3;
                i = 15;
            } else {
                strH = null;
                String strH5 = null;
                String strH6 = null;
                String strH7 = null;
                boolean z = true;
                int i2 = 0;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        strH = cVarB.h(serialDescriptor, 0);
                        i2 |= 1;
                    } else if (iU == 1) {
                        strH7 = cVarB.h(serialDescriptor, 1);
                        i2 |= 2;
                    } else if (iU == 2) {
                        strH6 = cVarB.h(serialDescriptor, 2);
                        i2 |= 4;
                    } else {
                        if (iU != 3) {
                            throw new UnknownFieldException(iU);
                        }
                        strH5 = cVarB.h(serialDescriptor, 3);
                        i2 |= 8;
                    }
                }
                strH2 = strH5;
                str = strH6;
                str2 = strH7;
                i = i2;
            }
            String str3 = strH;
            cVarB.c(serialDescriptor);
            return new PrivateKeyInfo(i, str3, str2, str, strH2, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, PrivateKeyInfo value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            PrivateKeyInfo.a(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            Y0 y0 = Y0.a;
            return new KSerializer[]{y0, y0, y0, y0};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ PrivateKeyInfo(int i, String str, String str2, String str3, String str4, T0 t0) {
        if (15 != (i & 15)) {
            E0.b(i, 15, a.a.getDescriptor());
        }
        this.userId = str;
        this.encPrivateKey = str2;
        this.encSymmetricKey = str3;
        this.exchangePublicKey = str4;
    }

    @JvmStatic
    public static final /* synthetic */ void a(PrivateKeyInfo self, d output, SerialDescriptor serialDesc) {
        output.n(serialDesc, 0, self.userId);
        output.n(serialDesc, 1, self.encPrivateKey);
        output.n(serialDesc, 2, self.encSymmetricKey);
        output.n(serialDesc, 3, self.exchangePublicKey);
    }

    public PrivateKeyInfo(String str, String str2, String str3, String str4) {
        Intrinsics.j(str, "userId");
        Intrinsics.j(str2, "encPrivateKey");
        Intrinsics.j(str3, "encSymmetricKey");
        Intrinsics.j(str4, "exchangePublicKey");
        this.userId = str;
        this.encPrivateKey = str2;
        this.encSymmetricKey = str3;
        this.exchangePublicKey = str4;
    }
}
