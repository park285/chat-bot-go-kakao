package Bp;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShopperOptionsMenu.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0012\f\u000e\n\u0013B-\b\u0004\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\n\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u000e\u0010\r\u0082\u0001\u0005\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"LBp/a;", "", "", "titleResId", "iconResId", "", "landingUrl", "optionsMenuId", "<init>", "(IILjava/lang/String;I)V", "a", "I", "c", "()I", "b", "Ljava/lang/String;", "getLandingUrl", "()Ljava/lang/String;", "d", "e", "LBp/a$a;", "LBp/a$b;", "LBp/a$c;", "LBp/a$d;", "LBp/a$e;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int titleResId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int iconResId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String landingUrl;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int optionsMenuId;

    /* JADX INFO: renamed from: Bp.a$a, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: ShopperOptionsMenu.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, d2 = {"LBp/a$a;", "LBp/a;", "", "landingUrl", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "d", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Cart extends a {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String landingUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Cart(String str) {
            super(2132020833, 2131231058, str, 3, null);
            Intrinsics.j(str, "landingUrl");
            this.landingUrl = str;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public String getLandingUrl() {
            return this.landingUrl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Cart) && Intrinsics.e(this.landingUrl, ((Cart) other).landingUrl);
        }

        public int hashCode() {
            return this.landingUrl.hashCode();
        }

        public String toString() {
            return "Cart(landingUrl=" + this.landingUrl + ")";
        }
    }

    /* JADX INFO: renamed from: Bp.a$b, reason: from toString */
    /* JADX INFO: compiled from: ShopperOptionsMenu.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, d2 = {"LBp/a$b;", "LBp/a;", "", "landingUrl", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "d", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Gift extends a {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String landingUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Gift(String str) {
            super(2132026351, 2131231067, str, 4, null);
            Intrinsics.j(str, "landingUrl");
            this.landingUrl = str;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public String getLandingUrl() {
            return this.landingUrl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Gift) && Intrinsics.e(this.landingUrl, ((Gift) other).landingUrl);
        }

        public int hashCode() {
            return this.landingUrl.hashCode();
        }

        public String toString() {
            return "Gift(landingUrl=" + this.landingUrl + ")";
        }
    }

    /* JADX INFO: renamed from: Bp.a$c, reason: from toString */
    /* JADX INFO: compiled from: ShopperOptionsMenu.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, d2 = {"LBp/a$c;", "LBp/a;", "", "landingUrl", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "d", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class My extends a {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String landingUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public My(String str) {
            super(2132020834, 2131231072, str, 2, null);
            Intrinsics.j(str, "landingUrl");
            this.landingUrl = str;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public String getLandingUrl() {
            return this.landingUrl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof My) && Intrinsics.e(this.landingUrl, ((My) other).landingUrl);
        }

        public int hashCode() {
            return this.landingUrl.hashCode();
        }

        public String toString() {
            return "My(landingUrl=" + this.landingUrl + ")";
        }
    }

    /* JADX INFO: renamed from: Bp.a$d, reason: from toString */
    /* JADX INFO: compiled from: ShopperOptionsMenu.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, d2 = {"LBp/a$d;", "LBp/a;", "", "landingUrl", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "d", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Search extends a {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String landingUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Search(String str) {
            super(2132024892, 2131231078, str, 1, null);
            Intrinsics.j(str, "landingUrl");
            this.landingUrl = str;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public String getLandingUrl() {
            return this.landingUrl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Search) && Intrinsics.e(this.landingUrl, ((Search) other).landingUrl);
        }

        public int hashCode() {
            return this.landingUrl.hashCode();
        }

        public String toString() {
            return "Search(landingUrl=" + this.landingUrl + ")";
        }
    }

    /* JADX INFO: compiled from: ShopperOptionsMenu.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"LBp/a$e;", "LBp/a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class e extends a {
        public static final e e = new e();

        public e() {
            super(2132020559, 2131231080, "", 5, null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof e);
        }

        public int hashCode() {
            return -743004459;
        }

        public String toString() {
            return "Setting";
        }
    }

    public /* synthetic */ a(int i, int i2, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, str, i3);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getIconResId() {
        return this.iconResId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getOptionsMenuId() {
        return this.optionsMenuId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getTitleResId() {
        return this.titleResId;
    }

    public a(int i, int i2, String str, int i3) {
        this.titleResId = i;
        this.iconResId = i2;
        this.landingUrl = str;
        this.optionsMenuId = i3;
    }
}
