package Co;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt___StringsKt;

/* JADX INFO: renamed from: Co.b, reason: from toString */
/* JADX INFO: compiled from: FeatureStat.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0010\u0010\t¨\u0006\u0018"}, d2 = {"LCo/b;", "", "", "key", "", "value", "<init>", "(Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getKey", "b", "I", "getValue", "c", "encodedValue", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final /* data */ class FeatureStatEntry {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String key;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int value;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String encodedValue;

    public FeatureStatEntry(String str, int i) {
        Intrinsics.j(str, "key");
        this.key = str;
        this.value = i;
        this.encodedValue = i <= 0 ? null : StringsKt___StringsKt.f2(str, 2) + "=" + i;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getEncodedValue() {
        return this.encodedValue;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeatureStatEntry)) {
            return false;
        }
        FeatureStatEntry featureStatEntry = (FeatureStatEntry) other;
        return Intrinsics.e(this.key, featureStatEntry.key) && this.value == featureStatEntry.value;
    }

    public int hashCode() {
        return (this.key.hashCode() * 31) + Integer.hashCode(this.value);
    }

    public String toString() {
        return "FeatureStatEntry(key=" + this.key + ", value=" + this.value + ")";
    }
}
