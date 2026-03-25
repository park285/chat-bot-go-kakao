package ry0;

import g50.a;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.z;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Xp.I, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Log.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001\u000bB/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\f\b\u0002\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0017¨\u0006\u0019"}, d2 = {"LXp/I;", "Lg50/a$b;", "", "available", "Lg50/a$b$b;", "key", "", "", "tags", "<init>", "(ZLg50/a$b$b;Ljava/util/Set;)V", "a", "Z", "getAvailable", "()Z", "setAvailable", "(Z)V", "b", "Lg50/a$b$b;", "getKey", "()Lg50/a$b$b;", "c", "Ljava/util/Set;", "()Ljava/util/Set;", "d", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1289I implements a.b {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean available;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final a.b.b<?> key;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Set<String> tags;

    /* JADX INFO: renamed from: Xp.I$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Log.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LXp/I$a;", "Lg50/a$b$b;", "LXp/I;", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion implements a.b.b<C1289I> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    public C1289I(boolean z, a.b.b<?> bVar, Set<String> set) {
        Intrinsics.j(bVar, "key");
        Intrinsics.j(set, "tags");
        this.available = z;
        this.key = bVar;
        this.tags = set;
    }

    public boolean a(int i, String str, String str2) {
        return a.b.a.b(this, i, str, str2);
    }

    public Set<String> b() {
        return this.tags;
    }

    public String c(String str) {
        return a.b.a.a(this, str);
    }

    public boolean getAvailable() {
        return this.available;
    }

    public a.b.b<?> getKey() {
        return this.key;
    }

    public /* synthetic */ C1289I(boolean z, a.b.b bVar, Set set, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? INSTANCE : bVar, (i & 4) != 0 ? z.d("core:loco") : set);
    }
}
