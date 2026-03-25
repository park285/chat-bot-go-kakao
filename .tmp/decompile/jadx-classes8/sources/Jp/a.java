package Jp;

import HU.h;
import com.kakao.talk.util.PhoneNumberUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;

/* JADX INFO: compiled from: ContactFromOs.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\rB3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u0012\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\r\u0010\fR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0014\u0010\fR\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011¨\u0006\u0018"}, d2 = {"LJp/a;", "", "", "id", "", "name", "phoneNumber", "rawPhoneNumber", "phoneticName", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "b", "()Ljava/lang/String;", "a", "J", "getId", "()J", "Ljava/lang/String;", "c", "e", "d", "f", "country", "g", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String phoneNumber;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String rawPhoneNumber;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String phoneticName;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String country;

    /* JADX INFO: renamed from: Jp.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: ContactFromOs.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LJp/a$a;", "", "<init>", "()V", "", "b", "(Ljava/lang/String;)Ljava/lang/String;", "", "MAX_FRIENDS_NAME_LENGTH", "I", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String b(String str) {
            return StringsKt___StringsKt.f2(n50.b.i(str, (char[]) null, 1, (Object) null), 20);
        }

        public Companion() {
        }
    }

    public a(long j, String str, String str2, String str3, String str4) {
        String strB;
        String strB2;
        Intrinsics.j(str2, "phoneNumber");
        Intrinsics.j(str3, "rawPhoneNumber");
        this.id = j;
        this.phoneNumber = str2;
        this.rawPhoneNumber = str3;
        this.name = (str == null || (strB2 = INSTANCE.b(str)) == null) ? "" : strB2;
        this.phoneticName = (str4 == null || (strB = INSTANCE.b(str4)) == null) ? "" : strB;
        String strH = h.a.h();
        this.country = strH != null ? strH : "";
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final String b() throws PhoneNumberUtils.UnSupportedCountryException {
        String strS = PhoneNumberUtils.a.s(this.phoneNumber, this.country);
        return strS == null ? "" : strS;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getPhoneticName() {
        return this.phoneticName;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getRawPhoneNumber() {
        return this.rawPhoneNumber;
    }
}
