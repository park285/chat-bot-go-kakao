package jq;

import jq.k;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocoReq.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\bB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Ljq/k;", "Ljq/f;", "Ljq/b;", "header", "Ljq/a;", "body", "<init>", "(Ljq/b;Ljq/a;)V", "a", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class k extends f {
    public /* synthetic */ k(LocoHeader locoHeader, LocoBody locoBody, DefaultConstructorMarker defaultConstructorMarker) {
        this(locoHeader, locoBody);
    }

    public k(LocoHeader locoHeader, LocoBody locoBody) {
        super(locoHeader, locoBody);
    }

    /* JADX INFO: compiled from: LocoReq.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Ljq/k$a;", "", "Ljq/d;", "method", "", "packetId", "", "status", "<init>", "(Ljq/d;IS)V", "", "key", "value", "h", "(Ljava/lang/String;Ljava/lang/Object;)Ljq/k$a;", "Ljq/k;", "d", "()Ljq/k;", "Ljq/b;", "a", "Lkotlin/Lazy;", "f", "()Ljq/b;", "header", "Ljq/a;", "b", "e", "()Ljq/a;", "body", "LdA0/k;", "c", "LdA0/k;", "bson", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Lazy header;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Lazy body;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final dA0.k bson;

        public a(final d dVar, final int i, final short s) {
            Intrinsics.j(dVar, "method");
            this.header = LazyKt__LazyJVMKt.b(new Function0() { // from class: jq.i
                public final Object invoke() {
                    return k.a.g(i, s, dVar, this);
                }
            });
            this.body = LazyKt__LazyJVMKt.b(new Function0() { // from class: jq.j
                public final Object invoke() {
                    return k.a.c(this.C);
                }
            });
            this.bson = new dA0.k();
        }

        public static final LocoBody c(a aVar) {
            return new LocoBody(aVar.bson);
        }

        public static final LocoHeader g(int i, short s, d dVar, a aVar) {
            return new LocoHeader(i, s, dVar, new dA0.j().a(aVar.bson).length);
        }

        public final k d() {
            return new k(f(), e(), null);
        }

        public final LocoBody e() {
            return (LocoBody) this.body.getValue();
        }

        public final LocoHeader f() {
            return (LocoHeader) this.header.getValue();
        }

        public final a h(String key, Object value) {
            Intrinsics.j(key, "key");
            this.bson.put(key, value);
            return this;
        }

        public /* synthetic */ a(d dVar, int i, short s, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(dVar, i, (i2 & 4) != 0 ? (short) 0 : s);
        }
    }
}
