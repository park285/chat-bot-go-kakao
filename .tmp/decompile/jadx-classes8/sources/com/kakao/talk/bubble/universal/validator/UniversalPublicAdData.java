package com.kakao.talk.bubble.universal.validator;

import My0.o;
import Py0.d;
import Qy0.T0;
import Qy0.Y0;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import xn.f;

/* JADX INFO: compiled from: UniversalPublicData.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\u001c#B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001c\u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010\u0016¨\u0006$"}, d2 = {"Lcom/kakao/talk/bubble/universal/validator/UniversalPublicAdData;", "", "", "ADM", "", "INFO", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/Boolean;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "c", "(Lcom/kakao/talk/bubble/universal/validator/UniversalPublicAdData;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "getADM$annotations", "()V", "b", "Ljava/lang/String;", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UniversalPublicAdData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final Boolean ADM;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String INFO;

    /* JADX INFO: compiled from: UniversalPublicData.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/universal/validator/UniversalPublicAdData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/universal/validator/UniversalPublicAdData;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<UniversalPublicAdData> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UniversalPublicAdData() {
        this((Boolean) null, (String) (0 == true ? 1 : 0), 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    @JvmStatic
    public static final /* synthetic */ void c(UniversalPublicAdData self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.ADM != null) {
            output.z(serialDesc, 0, f.e, self.ADM);
        }
        if (!output.o(serialDesc, 1) && self.INFO == null) {
            return;
        }
        output.z(serialDesc, 1, Y0.a, self.INFO);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Boolean getADM() {
        return this.ADM;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getINFO() {
        return this.INFO;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalPublicAdData)) {
            return false;
        }
        UniversalPublicAdData universalPublicAdData = (UniversalPublicAdData) other;
        return Intrinsics.e(this.ADM, universalPublicAdData.ADM) && Intrinsics.e(this.INFO, universalPublicAdData.INFO);
    }

    public int hashCode() {
        Boolean bool = this.ADM;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.INFO;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "UniversalPublicAdData(ADM=" + this.ADM + ", INFO=" + this.INFO + ")";
    }

    public /* synthetic */ UniversalPublicAdData(int i, Boolean bool, String str, T0 t0) {
        if ((i & 1) == 0) {
            this.ADM = null;
        } else {
            this.ADM = bool;
        }
        if ((i & 2) == 0) {
            this.INFO = null;
        } else {
            this.INFO = str;
        }
    }

    public UniversalPublicAdData(Boolean bool, String str) {
        this.ADM = bool;
        this.INFO = str;
    }

    public /* synthetic */ UniversalPublicAdData(Boolean bool, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : str);
    }
}
