package V80;

import V80.c;
import W80.h;
import com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingActivity;

/* JADX INFO: compiled from: DaggerPayAccountSwitchingComponent.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class a {

    /* JADX INFO: renamed from: V80.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DaggerPayAccountSwitchingComponent.java */
    public static final class C0179a implements c.a {
        @Override // V80.c.a
        public c create(String str) {
            Yv0.f.b(str);
            return new b(new e(), str);
        }

        public C0179a() {
        }
    }

    /* JADX INFO: compiled from: DaggerPayAccountSwitchingComponent.java */
    public static final class b implements c {
        public final e a;
        public final String b;
        public final b c;

        @Override // V80.c
        public h a() {
            return d();
        }

        public final U80.a c() {
            return f.a(this.a, this.b, e());
        }

        public final U80.b d() {
            return new U80.b(c());
        }

        public final L80.a e() {
            return g.a(this.a, this.b);
        }

        public b(e eVar, String str) {
            this.c = this;
            this.a = eVar;
            this.b = str;
        }

        @Override // V80.c
        public void b(PayAccountSwitchingActivity payAccountSwitchingActivity) {
        }
    }

    public static c.a a() {
        return new C0179a();
    }
}
