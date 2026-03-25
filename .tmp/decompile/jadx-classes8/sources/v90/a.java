package v90;

import android.content.Context;
import ry0.C2888i;
import ry0.C2889j;
import ry0.C2995f;
import ry0.C2998g;
import ry0.C3344b;
import ry0.InterfaceC2882d;
import ry0.M;
import v90.c;

/* JADX INFO: compiled from: DaggerOAuthComponent.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class a {

    /* JADX INFO: renamed from: v90.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DaggerOAuthComponent.java */
    public static final class C0502a implements c.a {
        @Override // v90.c.a
        public c create(Context context) {
            Yv0.f.b(context);
            return new b(new d(), new g(), new k(), new f90.e(), new f90.b(), context);
        }

        public C0502a() {
        }
    }

    /* JADX INFO: compiled from: DaggerOAuthComponent.java */
    public static final class b implements c {
        public Yv0.g<com.kakaopay.account.sdk.client.kakao.a> A;
        public Yv0.g<h90.e> B;
        public Yv0.g<h90.a> C;
        public Yv0.g<q90.a> D;
        public Yv0.g<t90.a> E;
        public Yv0.g<l90.b> F;
        public Yv0.g<l90.a> G;
        public Yv0.g<m90.b> H;
        public Yv0.g<m90.a> I;
        public Yv0.g<e90.a> J;
        public final g a;
        public final k b;
        public final b c;
        public Yv0.g<Context> d;
        public Yv0.g<c3.h<h3.f>> e;
        public Yv0.g<s90.a> f;
        public Yv0.g<C2888i> g;
        public Yv0.g<InterfaceC2882d> h;
        public Yv0.g<s90.c> i;
        public Yv0.g<s90.b> j;
        public Yv0.g<q90.c> k;
        public Yv0.g<String> l;
        public Yv0.g<String> m;
        public Yv0.g<t90.d> n;
        public Yv0.g<w90.i> o;
        public Yv0.g<t90.g> p;
        public Yv0.g<w90.m> q;
        public Yv0.g<M> r;
        public Yv0.g<q90.b> s;
        public Yv0.g<q90.d> t;
        public Yv0.g<j90.b> u;
        public Yv0.g<j90.a> v;
        public Yv0.g<w90.b> w;
        public Yv0.g<w90.f> x;
        public Yv0.g<w90.k> y;
        public Yv0.g<w90.d> z;

        @Override // v90.c
        public m90.a a() {
            return (m90.a) this.I.get();
        }

        @Override // v90.c
        public void b(C2995f c2995f) {
            m(c2995f);
        }

        @Override // v90.c
        public w90.f c() {
            return new w90.f((w90.i) this.o.get());
        }

        @Override // v90.c
        public com.kakaopay.account.sdk.client.pay.a d() {
            return new com.kakaopay.account.sdk.client.pay.a(new e90.b(), (h90.a) this.C.get(), (InterfaceC2882d) this.h.get(), (j90.a) this.v.get(), s(), n());
        }

        @Override // v90.c
        public h90.a e() {
            return (h90.a) this.C.get();
        }

        @Override // v90.c
        public l90.a f() {
            return (l90.a) this.G.get();
        }

        @Override // v90.c
        public j90.a g() {
            return (j90.a) this.v.get();
        }

        @Override // v90.c
        public InterfaceC2882d h() {
            return (InterfaceC2882d) this.h.get();
        }

        @Override // v90.c
        public e90.a i() {
            return (e90.a) this.J.get();
        }

        @Override // v90.c
        public w90.b j() {
            return new w90.b((w90.i) this.o.get());
        }

        public final void k(d dVar, g gVar, k kVar, f90.e eVar, f90.b bVar, Context context) {
            Yv0.c cVarA = Yv0.d.a(context);
            this.d = cVarA;
            this.e = Yv0.b.d(f90.d.a(bVar, cVarA));
            Yv0.g<s90.a> gVarD = Yv0.b.d(f90.c.a(bVar));
            this.f = gVarD;
            C2889j c2889jA = C2889j.a(this.e, gVarD);
            this.g = c2889jA;
            Yv0.g<InterfaceC2882d> gVarD2 = Yv0.b.d(c2889jA);
            this.h = gVarD2;
            s90.d dVarA = s90.d.a(gVarD2);
            this.i = dVarA;
            this.j = Yv0.b.d(dVarA);
            this.k = i.a(gVar);
            e eVarA = e.a(dVar);
            this.l = eVarA;
            f fVarA = f.a(dVar, eVarA);
            this.m = fVarA;
            t90.e eVarA2 = t90.e.a(this.k, fVarA, this.l);
            this.n = eVarA2;
            this.o = Yv0.b.d(eVarA2);
            t90.h hVarA = t90.h.a(this.j);
            this.p = hVarA;
            this.q = Yv0.b.d(hVarA);
            this.r = Yv0.b.d(h.a(gVar));
            this.s = m.a(kVar);
            l lVarA = l.a(kVar);
            this.t = lVarA;
            j90.c cVarA2 = j90.c.a(this.s, lVarA, this.h);
            this.u = cVarA2;
            this.v = Yv0.b.d(cVarA2);
            this.w = w90.c.a(this.o);
            this.x = w90.g.a(this.o);
            this.y = w90.l.a(this.o);
            w90.e eVarA3 = w90.e.a(this.o);
            this.z = eVarA3;
            this.A = h90.c.a(this.w, this.x, this.y, eVarA3, this.h);
            this.B = h90.f.a(this.h);
        }

        public final void l(d dVar, g gVar, k kVar, f90.e eVar, f90.b bVar, Context context) {
            this.C = Yv0.b.d(f90.f.a(eVar, this.A, this.B));
            j jVarA = j.a(gVar);
            this.D = jVarA;
            t90.b bVarA = t90.b.a(jVarA);
            this.E = bVarA;
            l90.c cVarA = l90.c.a(this.h, bVarA);
            this.F = cVarA;
            this.G = Yv0.b.d(cVarA);
            m90.c cVarA2 = m90.c.a(this.h);
            this.H = cVarA2;
            this.I = Yv0.b.d(cVarA2);
            this.J = Yv0.b.d(e90.c.a());
        }

        public final C2995f m(C2995f c2995f) {
            C2998g.a(c2995f, o());
            C2998g.b(c2995f, r());
            C2998g.c(c2995f, u());
            return c2995f;
        }

        public final t90.a n() {
            return new t90.a(j.c(this.a));
        }

        public final o90.b o() {
            return new o90.b((s90.b) this.j.get(), n());
        }

        public final w90.d p() {
            return new w90.d((w90.i) this.o.get());
        }

        public final t90.c q() {
            return new t90.c(m.c(this.b));
        }

        public final y90.b r() {
            return new y90.b(j(), c(), t(), p(), (s90.b) this.j.get());
        }

        public final t90.f s() {
            return new t90.f(l.c(this.b));
        }

        public final w90.k t() {
            return new w90.k((w90.i) this.o.get());
        }

        public final C3344b u() {
            return new C3344b(q(), (w90.m) this.q.get(), s(), (M) this.r.get());
        }

        public b(d dVar, g gVar, k kVar, f90.e eVar, f90.b bVar, Context context) {
            this.c = this;
            this.a = gVar;
            this.b = kVar;
            k(dVar, gVar, kVar, eVar, bVar, context);
            l(dVar, gVar, kVar, eVar, bVar, context);
        }
    }

    public static c.a a() {
        return new C0502a();
    }
}
