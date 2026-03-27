package Gu;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Gu.b, reason: from toString */
/* JADX INFO: compiled from: DrawerEntryPointReferrer.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"LGu/b;", "", "LGu/d;", "subscriptionReferrer", "LGu/a;", "entryPointReferrer", "<init>", "(LGu/d;LGu/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LGu/d;", "b", "()LGu/d;", "LGu/a;", "()LGu/a;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DrawerNavigateReferrer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final DrawerSubscriptionReferrer subscriptionReferrer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final a entryPointReferrer;

    public DrawerNavigateReferrer(DrawerSubscriptionReferrer drawerSubscriptionReferrer, a aVar) {
        Intrinsics.j(drawerSubscriptionReferrer, "subscriptionReferrer");
        Intrinsics.j(aVar, "entryPointReferrer");
        this.subscriptionReferrer = drawerSubscriptionReferrer;
        this.entryPointReferrer = aVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getEntryPointReferrer() {
        return this.entryPointReferrer;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final DrawerSubscriptionReferrer getSubscriptionReferrer() {
        return this.subscriptionReferrer;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DrawerNavigateReferrer)) {
            return false;
        }
        DrawerNavigateReferrer drawerNavigateReferrer = (DrawerNavigateReferrer) other;
        return Intrinsics.e(this.subscriptionReferrer, drawerNavigateReferrer.subscriptionReferrer) && this.entryPointReferrer == drawerNavigateReferrer.entryPointReferrer;
    }

    public int hashCode() {
        return (this.subscriptionReferrer.hashCode() * 31) + this.entryPointReferrer.hashCode();
    }

    public String toString() {
        return "DrawerNavigateReferrer(subscriptionReferrer=" + this.subscriptionReferrer + ", entryPointReferrer=" + this.entryPointReferrer + ")";
    }
}
