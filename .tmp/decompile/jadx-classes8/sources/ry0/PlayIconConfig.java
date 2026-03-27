package ry0;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o1.c;

/* JADX INFO: renamed from: bu.C0, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: ExpiringMediaAlarmBubble.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0082\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0012B\u0019\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0019"}, d2 = {"Lbu/C0;", "", "Lbu/D0;", "size", "Lo1/c;", "position", "<init>", "(Lbu/D0;Lo1/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lbu/D0;", "b", "()Lbu/D0;", "Lo1/c;", "()Lo1/c;", "c", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PlayIconConfig {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final EnumC1744D0 size;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final c position;

    /* JADX INFO: renamed from: bu.C0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ExpiringMediaAlarmBubble.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lbu/C0$a;", "", "<init>", "()V", "", "thumbnailSize", "Lbu/C0;", "a", "(I)Lbu/C0;", "b", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PlayIconConfig a(int thumbnailSize) {
            return thumbnailSize != 1 ? (thumbnailSize == 2 || thumbnailSize == 4) ? new PlayIconConfig(EnumC1744D0.MEDIUM, c.a.c()) : new PlayIconConfig(EnumC1744D0.SMALL, c.a.c()) : new PlayIconConfig(EnumC1744D0.LARGE, c.a.e());
        }

        public final PlayIconConfig b(int thumbnailSize) {
            return thumbnailSize == 1 ? new PlayIconConfig(EnumC1744D0.LARGE, c.a.e()) : new PlayIconConfig(EnumC1744D0.MEDIUM, c.a.c());
        }

        public Companion() {
        }
    }

    public PlayIconConfig(EnumC1744D0 enumC1744D0, c cVar) {
        Intrinsics.j(enumC1744D0, "size");
        Intrinsics.j(cVar, "position");
        this.size = enumC1744D0;
        this.position = cVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final c getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final EnumC1744D0 getSize() {
        return this.size;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayIconConfig)) {
            return false;
        }
        PlayIconConfig playIconConfig = (PlayIconConfig) other;
        return this.size == playIconConfig.size && Intrinsics.e(this.position, playIconConfig.position);
    }

    public int hashCode() {
        return (this.size.hashCode() * 31) + this.position.hashCode();
    }

    public String toString() {
        return "PlayIconConfig(size=" + this.size + ", position=" + this.position + ")";
    }
}
