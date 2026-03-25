package com.kakao.talk.featureconfig.model;

import Kp.b;
import My0.o;
import My0.p;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.f;
import Qy0.i0;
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
import ry0.C0989d;

/* JADX INFO: compiled from: ExpiringMediaConfig.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002!,B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B;\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010\"\u0012\u0004\b%\u0010&\u001a\u0004\b#\u0010$R&\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010'\u0012\u0004\b*\u0010&\u001a\u0004\b(\u0010)R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\"\u001a\u0004\b+\u0010$¨\u0006-"}, d2 = {"Lcom/kakao/talk/featureconfig/model/TargetUser;", "", "", "n", "", "r", "<init>", "(JLjava/util/List;)V", "", "seen0", "remainder", "LQy0/T0;", "serializationConstructorMarker", "(IJLjava/util/List;JLQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "f", "(Lcom/kakao/talk/featureconfig/model/TargetUser;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "e", "()Z", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "b", "()J", "getN$annotations", "()V", "Ljava/util/List;", "c", "()Ljava/util/List;", "getR$annotations", "d", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TargetUser {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int d = 8;

    @JvmField
    public static final KSerializer<Object>[] e = {null, new f<>(i0.a), null};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long n;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final List<Long> r;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final long remainder;

    /* JADX INFO: compiled from: ExpiringMediaConfig.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/featureconfig/model/TargetUser$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/featureconfig/model/TargetUser;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<TargetUser> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaConfig.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/featureconfig/model/TargetUser.$serializer", "LQy0/N;", "Lcom/kakao/talk/featureconfig/model/TargetUser;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/featureconfig/model/TargetUser;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/featureconfig/model/TargetUser;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<TargetUser> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.featureconfig.model.TargetUser", aVar, 3);
            j0.p("n", false);
            j0.p("r", false);
            j0.p("remainder", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final TargetUser deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            List list;
            long jD;
            long j;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = TargetUser.e;
            List list2 = null;
            if (cVarB.i()) {
                long jD2 = cVarB.d(serialDescriptor, 0);
                list = (List) cVarB.s(serialDescriptor, 1, cVarArr[1], (Object) null);
                jD = cVarB.d(serialDescriptor, 2);
                i = 7;
                j = jD2;
            } else {
                long jD3 = 0;
                boolean z = true;
                int i2 = 0;
                long jD4 = 0;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        jD4 = cVarB.d(serialDescriptor, 0);
                        i2 |= 1;
                    } else if (iU == 1) {
                        list2 = (List) cVarB.s(serialDescriptor, 1, cVarArr[1], list2);
                        i2 |= 2;
                    } else {
                        if (iU != 2) {
                            throw new UnknownFieldException(iU);
                        }
                        jD3 = cVarB.d(serialDescriptor, 2);
                        i2 |= 4;
                    }
                }
                i = i2;
                list = list2;
                jD = jD3;
                j = jD4;
            }
            cVarB.c(serialDescriptor);
            return new TargetUser(i, j, list, jD, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, TargetUser value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            TargetUser.f(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?> kSerializer = TargetUser.e[1];
            i0 i0Var = i0.a;
            return new KSerializer[]{i0Var, kSerializer, i0Var};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ TargetUser(int i, long j, List list, long j2, T0 t0) {
        if (3 != (i & 3)) {
            E0.b(i, 3, a.a.getDescriptor());
        }
        this.n = j;
        this.r = list;
        if ((i & 4) != 0) {
            this.remainder = j2;
            return;
        }
        long j3 = 0;
        if (j > 0) {
            long jL = C0989d.a(b.a).l() % j;
            j3 = jL + (j & (((jL ^ j) & ((-jL) | jL)) >> 63));
        }
        this.remainder = j3;
    }

    @JvmStatic
    public static final /* synthetic */ void f(TargetUser self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = e;
        output.s(serialDesc, 0, self.n);
        output.B(serialDesc, 1, pVarArr[1], self.r);
        if (!output.o(serialDesc, 2)) {
            long j = self.remainder;
            long j2 = 0;
            if (self.n > 0) {
                long jL = C0989d.a(b.a).l();
                long j3 = self.n;
                long j4 = jL % j3;
                j2 = (j3 & (((j4 ^ j3) & ((-j4) | j4)) >> 63)) + j4;
            }
            if (j == j2) {
                return;
            }
        }
        output.s(serialDesc, 2, self.remainder);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getN() {
        return this.n;
    }

    public final List<Long> c() {
        return this.r;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getRemainder() {
        return this.remainder;
    }

    public final boolean e() {
        return this.r.contains(Long.valueOf(this.remainder));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TargetUser)) {
            return false;
        }
        TargetUser targetUser = (TargetUser) other;
        return this.n == targetUser.n && Intrinsics.e(this.r, targetUser.r);
    }

    public int hashCode() {
        return (Long.hashCode(this.n) * 31) + this.r.hashCode();
    }

    public String toString() {
        return "TargetUser(n=" + this.n + ", r=" + this.r + ")";
    }

    public TargetUser(long j, List<Long> list) {
        Intrinsics.j(list, "r");
        this.n = j;
        this.r = list;
        long j2 = 0;
        if (j > 0) {
            long jL = C0989d.a(b.a).l() % j;
            j2 = jL + (j & (((jL ^ j) & ((-jL) | jL)) >> 63));
        }
        this.remainder = j2;
    }
}
