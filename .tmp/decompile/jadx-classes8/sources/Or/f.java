package Or;

/* JADX INFO: compiled from: UserRepositoryV2Impl_Factory.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class f implements Yv0.c<e> {
    public final mx0.a<Jr.e> a;
    public final mx0.a<Lr.a> b;
    public final mx0.a<Rr.b> c;
    public final mx0.a<Pr.f<Pr.a>> d;

    public f(mx0.a<Jr.e> aVar, mx0.a<Lr.a> aVar2, mx0.a<Rr.b> aVar3, mx0.a<Pr.f<Pr.a>> aVar4) {
        this.a = aVar;
        this.b = aVar2;
        this.c = aVar3;
        this.d = aVar4;
    }

    public static f a(mx0.a<Jr.e> aVar, mx0.a<Lr.a> aVar2, mx0.a<Rr.b> aVar3, mx0.a<Pr.f<Pr.a>> aVar4) {
        return new f(aVar, aVar2, aVar3, aVar4);
    }

    public static e c(Jr.e eVar, Lr.a aVar, Rr.b bVar, Pr.f<Pr.a> fVar) {
        return new e(eVar, aVar, bVar, fVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((Jr.e) this.a.get(), (Lr.a) this.b.get(), (Rr.b) this.c.get(), (Pr.f) this.d.get());
    }
}
