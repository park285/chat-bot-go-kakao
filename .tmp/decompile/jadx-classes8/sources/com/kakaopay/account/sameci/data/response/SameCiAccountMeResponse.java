package com.kakaopay.account.sameci.data.response;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import Qy0.f;
import com.kakaopay.account.sameci.data.response.SameCiAccountMeItemResponse;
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

/* JADX INFO: compiled from: SameCiResponse.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\r\b\u0081\b\u0018\u0000 &2\u00020\u0001:\u0002\u001d&B5\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 R \u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010$\u0012\u0004\b%\u0010\"\u001a\u0004\b#\u0010\u0016¨\u0006'"}, d2 = {"Lcom/kakaopay/account/sameci/data/response/SameCiAccountMeResponse;", "", "", "seen0", "", "Lcom/kakaopay/account/sameci/data/response/SameCiAccountMeItemResponse;", "duplicatedAccountList", "", "displayId", "LQy0/T0;", "serializationConstructorMarker", "<init>", "(ILjava/util/List;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "d", "(Lcom/kakaopay/account/sameci/data/response/SameCiAccountMeResponse;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "c", "()Ljava/util/List;", "getDuplicatedAccountList$annotations", "()V", "b", "Ljava/lang/String;", "getDisplayId$annotations", "Companion", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SameCiAccountMeResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int c = 8;

    @JvmField
    public static final KSerializer<Object>[] d = {new f<>(SameCiAccountMeItemResponse.a.a), null};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final List<SameCiAccountMeItemResponse> duplicatedAccountList;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String displayId;

    /* JADX INFO: compiled from: SameCiResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakaopay/account/sameci/data/response/SameCiAccountMeResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakaopay/account/sameci/data/response/SameCiAccountMeResponse;", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<SameCiAccountMeResponse> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: SameCiResponse.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakaopay/account/sameci/data/response/SameCiAccountMeResponse.$serializer", "LQy0/N;", "Lcom/kakaopay/account/sameci/data/response/SameCiAccountMeResponse;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakaopay/account/sameci/data/response/SameCiAccountMeResponse;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakaopay/account/sameci/data/response/SameCiAccountMeResponse;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<SameCiAccountMeResponse> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            J0 j0 = new J0("com.kakaopay.account.sameci.data.response.SameCiAccountMeResponse", aVar, 2);
            j0.p("duplicated_accounts", false);
            j0.p("display_id", false);
            descriptor = j0;
            b = 8;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final SameCiAccountMeResponse deserialize(Decoder decoder) throws UnknownFieldException {
            List list;
            String strH;
            int i;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = SameCiAccountMeResponse.d;
            T0 t0 = null;
            if (cVarB.i()) {
                list = (List) cVarB.s(serialDescriptor, 0, cVarArr[0], (Object) null);
                strH = cVarB.h(serialDescriptor, 1);
                i = 3;
            } else {
                boolean z = true;
                int i2 = 0;
                List list2 = null;
                String strH2 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        list2 = (List) cVarB.s(serialDescriptor, 0, cVarArr[0], list2);
                        i2 |= 1;
                    } else {
                        if (iU != 1) {
                            throw new UnknownFieldException(iU);
                        }
                        strH2 = cVarB.h(serialDescriptor, 1);
                        i2 |= 2;
                    }
                }
                list = list2;
                strH = strH2;
                i = i2;
            }
            cVarB.c(serialDescriptor);
            return new SameCiAccountMeResponse(i, list, strH, t0);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, SameCiAccountMeResponse value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            SameCiAccountMeResponse.d(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{SameCiAccountMeResponse.d[0], Y0.a};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ SameCiAccountMeResponse(int i, List list, String str, T0 t0) {
        if (3 != (i & 3)) {
            E0.b(i, 3, a.a.getDescriptor());
        }
        this.duplicatedAccountList = list;
        this.displayId = str;
    }

    @JvmStatic
    public static final /* synthetic */ void d(SameCiAccountMeResponse self, d output, SerialDescriptor serialDesc) {
        output.B(serialDesc, 0, d[0], self.duplicatedAccountList);
        output.n(serialDesc, 1, self.displayId);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDisplayId() {
        return this.displayId;
    }

    public final List<SameCiAccountMeItemResponse> c() {
        return this.duplicatedAccountList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SameCiAccountMeResponse)) {
            return false;
        }
        SameCiAccountMeResponse sameCiAccountMeResponse = (SameCiAccountMeResponse) other;
        return Intrinsics.e(this.duplicatedAccountList, sameCiAccountMeResponse.duplicatedAccountList) && Intrinsics.e(this.displayId, sameCiAccountMeResponse.displayId);
    }

    public int hashCode() {
        return (this.duplicatedAccountList.hashCode() * 31) + this.displayId.hashCode();
    }

    public String toString() {
        return "SameCiAccountMeResponse(duplicatedAccountList=" + this.duplicatedAccountList + ", displayId=" + this.displayId + ")";
    }
}
