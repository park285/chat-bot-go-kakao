package M80;

import M80.c;
import androidx.lifecycle.i0;
import com.kakaopay.account.sameci.PaySameCiActivity;
import java.util.Collections;
import java.util.Map;
import ry0.C0758d;
import ry0.C0771q;
import ry0.C0779r;

/* JADX INFO: compiled from: DaggerSameCiComponent.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class a {

    /* JADX INFO: renamed from: M80.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DaggerSameCiComponent.java */
    public static final class C0078a implements c.a {
        @Override // M80.c.a
        public c a(String str, boolean z, boolean z2) {
            Yv0.f.b(str);
            Yv0.f.b(Boolean.valueOf(z));
            Yv0.f.b(Boolean.valueOf(z2));
            return new b(new f(), str, Boolean.valueOf(z), Boolean.valueOf(z2));
        }

        public C0078a() {
        }
    }

    /* JADX INFO: compiled from: DaggerSameCiComponent.java */
    public static final class b implements c {
        public final b a;
        public Yv0.g<String> b;
        public Yv0.g<L80.a> c;
        public Yv0.g<L80.c> d;
        public Yv0.g<L80.d> e;
        public Yv0.g<Boolean> f;
        public Yv0.g<Boolean> g;
        public Yv0.g<C0771q> h;

        @Override // M80.c
        public void a(PaySameCiActivity paySameCiActivity) {
            c(paySameCiActivity);
        }

        public final void b(f fVar, String str, Boolean bool, Boolean bool2) {
            Yv0.c cVarA = Yv0.d.a(str);
            this.b = cVarA;
            h hVarA = h.a(fVar, cVarA);
            this.c = hVarA;
            g gVarA = g.a(fVar, this.b, hVarA);
            this.d = gVarA;
            this.e = L80.e.a(gVarA);
            this.f = Yv0.d.a(bool);
            Yv0.c cVarA2 = Yv0.d.a(bool2);
            this.g = cVarA2;
            this.h = C0779r.a(this.e, this.f, cVarA2);
        }

        public final PaySameCiActivity c(PaySameCiActivity paySameCiActivity) {
            C0758d.a(paySameCiActivity, e());
            return paySameCiActivity;
        }

        public final Map<Class<? extends i0>, mx0.a<i0>> d() {
            return Collections.singletonMap(C0771q.class, this.h);
        }

        public final d e() {
            return new d(d());
        }

        public b(f fVar, String str, Boolean bool, Boolean bool2) {
            this.a = this;
            b(fVar, str, bool, bool2);
        }
    }

    public static c.a a() {
        return new C0078a();
    }
}
