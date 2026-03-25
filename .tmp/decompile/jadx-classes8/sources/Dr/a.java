package Dr;

import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InAppBrowserOpenType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"LDr/a;", "", "<init>", "()V", "b", "a", "c", "LDr/a$a;", "LDr/a$b;", "LDr/a$c;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class a {

    /* JADX INFO: renamed from: Dr.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: InAppBrowserOpenType.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"LDr/a$a;", "LDr/a;", "Landroid/content/Intent;", "intent", "<init>", "(Landroid/content/Intent;)V", "a", "Landroid/content/Intent;", "()Landroid/content/Intent;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0014a extends a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Intent intent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0014a(Intent intent) {
            super(null);
            Intrinsics.j(intent, "intent");
            this.intent = intent;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Intent getIntent() {
            return this.intent;
        }
    }

    /* JADX INFO: compiled from: InAppBrowserOpenType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LDr/a$b;", "LDr/a;", "<init>", "()V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends a {
        public static final b a = new b();

        public b() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: InAppBrowserOpenType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LDr/a$c;", "LDr/a;", "<init>", "()V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends a {
        public static final c a = new c();

        public c() {
            super(null);
        }
    }

    public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public a() {
    }
}
