package com.kakao.talk.featureconfig.model;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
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

/* JADX INFO: compiled from: ExpiringMediaConfig.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0002/ B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nBC\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\t\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010!\u0012\u0004\b#\u0010$\u001a\u0004\b\"\u0010\u001bR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010&\u0012\u0004\b)\u0010$\u001a\u0004\b'\u0010(R \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010&\u0012\u0004\b+\u0010$\u001a\u0004\b*\u0010(R \u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010!\u0012\u0004\b,\u0010$\u001a\u0004\b%\u0010\u001bR \u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010!\u0012\u0004\b.\u0010$\u001a\u0004\b-\u0010\u001b¨\u00060"}, d2 = {"Lcom/kakao/talk/featureconfig/model/ExpiringMediaControlPolicy;", "", "", "minAlertIntervalDays", "", "collectStartOffsetDays", "collectDurationDays", "alertTriggerHour", "minMediaCountForAlert", "<init>", "(IJJII)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IIJJIILQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "g", "(Lcom/kakao/talk/featureconfig/model/ExpiringMediaControlPolicy;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "e", "getMinAlertIntervalDays$annotations", "()V", "b", "J", "d", "()J", "getCollectStartOffsetDays$annotations", "c", "getCollectDurationDays$annotations", "getAlertTriggerHour$annotations", "f", "getMinMediaCountForAlert$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ExpiringMediaControlPolicy {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final ExpiringMediaControlPolicy f = new ExpiringMediaControlPolicy(7, 1, 7, 9, 10);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int minAlertIntervalDays;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long collectStartOffsetDays;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final long collectDurationDays;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final int alertTriggerHour;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final int minMediaCountForAlert;

    /* JADX INFO: compiled from: ExpiringMediaConfig.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/kakao/talk/featureconfig/model/ExpiringMediaControlPolicy$Companion;", "", "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/featureconfig/model/ExpiringMediaControlPolicy;", "serializer", "()Lkotlinx/serialization/KSerializer;", "DEFAULT", "Lcom/kakao/talk/featureconfig/model/ExpiringMediaControlPolicy;", "a", "()Lcom/kakao/talk/featureconfig/model/ExpiringMediaControlPolicy;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ExpiringMediaControlPolicy a() {
            return ExpiringMediaControlPolicy.f;
        }

        public final KSerializer<ExpiringMediaControlPolicy> serializer() {
            return a.a;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaConfig.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/featureconfig/model/ExpiringMediaControlPolicy.$serializer", "LQy0/N;", "Lcom/kakao/talk/featureconfig/model/ExpiringMediaControlPolicy;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/featureconfig/model/ExpiringMediaControlPolicy;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/featureconfig/model/ExpiringMediaControlPolicy;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<ExpiringMediaControlPolicy> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.featureconfig.model.ExpiringMediaControlPolicy", aVar, 5);
            j0.p("N", false);
            j0.p("D", false);
            j0.p("E", false);
            j0.p("H", false);
            j0.p("M", false);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ExpiringMediaControlPolicy deserialize(Decoder decoder) throws UnknownFieldException {
            int iE;
            int iE2;
            int iE3;
            int i;
            long j;
            long j2;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            if (cVarB.i()) {
                iE = cVarB.e(serialDescriptor, 0);
                long jD = cVarB.d(serialDescriptor, 1);
                long jD2 = cVarB.d(serialDescriptor, 2);
                iE2 = cVarB.e(serialDescriptor, 3);
                iE3 = cVarB.e(serialDescriptor, 4);
                i = 31;
                j = jD;
                j2 = jD2;
            } else {
                boolean z = true;
                iE = 0;
                int i2 = 0;
                long jD3 = 0;
                long jD4 = 0;
                int iE4 = 0;
                int iE5 = 0;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        iE = cVarB.e(serialDescriptor, 0);
                        i2 |= 1;
                    } else if (iU == 1) {
                        jD3 = cVarB.d(serialDescriptor, 1);
                        i2 |= 2;
                    } else if (iU == 2) {
                        jD4 = cVarB.d(serialDescriptor, 2);
                        i2 |= 4;
                    } else if (iU == 3) {
                        iE4 = cVarB.e(serialDescriptor, 3);
                        i2 |= 8;
                    } else {
                        if (iU != 4) {
                            throw new UnknownFieldException(iU);
                        }
                        iE5 = cVarB.e(serialDescriptor, 4);
                        i2 |= 16;
                    }
                }
                iE2 = iE4;
                iE3 = iE5;
                i = i2;
                j = jD3;
                j2 = jD4;
            }
            int i3 = iE;
            cVarB.c(serialDescriptor);
            return new ExpiringMediaControlPolicy(i, i3, j, j2, iE2, iE3, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, ExpiringMediaControlPolicy value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            ExpiringMediaControlPolicy.g(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            X x = X.a;
            i0 i0Var = i0.a;
            return new KSerializer[]{x, i0Var, i0Var, x, x};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ ExpiringMediaControlPolicy(int i, int i2, long j, long j2, int i3, int i4, T0 t0) {
        if (31 != (i & 31)) {
            E0.b(i, 31, a.a.getDescriptor());
        }
        this.minAlertIntervalDays = i2;
        this.collectStartOffsetDays = j;
        this.collectDurationDays = j2;
        this.alertTriggerHour = i3;
        this.minMediaCountForAlert = i4;
    }

    @JvmStatic
    public static final /* synthetic */ void g(ExpiringMediaControlPolicy self, d output, SerialDescriptor serialDesc) {
        output.l(serialDesc, 0, self.minAlertIntervalDays);
        output.s(serialDesc, 1, self.collectStartOffsetDays);
        output.s(serialDesc, 2, self.collectDurationDays);
        output.l(serialDesc, 3, self.alertTriggerHour);
        output.l(serialDesc, 4, self.minMediaCountForAlert);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getAlertTriggerHour() {
        return this.alertTriggerHour;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getCollectDurationDays() {
        return this.collectDurationDays;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getCollectStartOffsetDays() {
        return this.collectStartOffsetDays;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getMinAlertIntervalDays() {
        return this.minAlertIntervalDays;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExpiringMediaControlPolicy)) {
            return false;
        }
        ExpiringMediaControlPolicy expiringMediaControlPolicy = (ExpiringMediaControlPolicy) other;
        return this.minAlertIntervalDays == expiringMediaControlPolicy.minAlertIntervalDays && this.collectStartOffsetDays == expiringMediaControlPolicy.collectStartOffsetDays && this.collectDurationDays == expiringMediaControlPolicy.collectDurationDays && this.alertTriggerHour == expiringMediaControlPolicy.alertTriggerHour && this.minMediaCountForAlert == expiringMediaControlPolicy.minMediaCountForAlert;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getMinMediaCountForAlert() {
        return this.minMediaCountForAlert;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.minAlertIntervalDays) * 31) + Long.hashCode(this.collectStartOffsetDays)) * 31) + Long.hashCode(this.collectDurationDays)) * 31) + Integer.hashCode(this.alertTriggerHour)) * 31) + Integer.hashCode(this.minMediaCountForAlert);
    }

    public String toString() {
        return "ExpiringMediaControlPolicy(minAlertIntervalDays=" + this.minAlertIntervalDays + ", collectStartOffsetDays=" + this.collectStartOffsetDays + ", collectDurationDays=" + this.collectDurationDays + ", alertTriggerHour=" + this.alertTriggerHour + ", minMediaCountForAlert=" + this.minMediaCountForAlert + ")";
    }

    public ExpiringMediaControlPolicy(int i, long j, long j2, int i2, int i3) {
        this.minAlertIntervalDays = i;
        this.collectStartOffsetDays = j;
        this.collectDurationDays = j2;
        this.alertTriggerHour = i2;
        this.minMediaCountForAlert = i3;
    }
}
