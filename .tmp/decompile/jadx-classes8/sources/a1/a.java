package a1;

import androidx.compose.runtime.i1;
import androidx.compose.runtime.j1;
import androidx.compose.runtime.p0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import v1.I;

/* JADX INFO: compiled from: TalkColorPalette.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\bv\b\u0007\u0018\u00002\u00020\u0001B§\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0002\u0012\u0006\u0010\u0018\u001a\u00020\u0002\u0012\u0006\u0010\u0019\u001a\u00020\u0002\u0012\u0006\u0010\u001a\u001a\u00020\u0002\u0012\u0006\u0010\u001b\u001a\u00020\u0002\u0012\u0006\u0010\u001c\u001a\u00020\u0002\u0012\u0006\u0010\u001d\u001a\u00020\u0002\u0012\u0006\u0010\u001e\u001a\u00020\u0002\u0012\u0006\u0010\u001f\u001a\u00020\u0002\u0012\u0006\u0010 \u001a\u00020\u0002\u0012\u0006\u0010!\u001a\u00020\u0002\u0012\u0006\u0010\"\u001a\u00020\u0002\u0012\u0006\u0010#\u001a\u00020\u0002\u0012\u0006\u0010$\u001a\u00020\u0002\u0012\u0006\u0010%\u001a\u00020\u0002\u0012\u0006\u0010&\u001a\u00020\u0002¢\u0006\u0004\b'\u0010(R+\u0010\u0003\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R+\u0010\u0004\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b0\u0010+\u001a\u0004\b1\u0010-\"\u0004\b2\u0010/R+\u0010\u0005\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b3\u0010+\u001a\u0004\b4\u0010-\"\u0004\b5\u0010/R+\u0010\u0006\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b6\u0010+\u001a\u0004\b7\u0010-\"\u0004\b8\u0010/R+\u0010\u0007\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b9\u0010+\u001a\u0004\b:\u0010-\"\u0004\b;\u0010/R+\u0010\b\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b<\u0010+\u001a\u0004\b=\u0010-\"\u0004\b>\u0010/R+\u0010\t\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b?\u0010+\u001a\u0004\b@\u0010-\"\u0004\bA\u0010/R+\u0010\n\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bB\u0010+\u001a\u0004\bC\u0010-\"\u0004\bD\u0010/R+\u0010\u000b\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bE\u0010+\u001a\u0004\bF\u0010-\"\u0004\bG\u0010/R+\u0010\f\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bH\u0010+\u001a\u0004\bI\u0010-\"\u0004\bJ\u0010/R+\u0010\r\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bK\u0010+\u001a\u0004\bL\u0010-\"\u0004\bM\u0010/R+\u0010\u000e\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bN\u0010+\u001a\u0004\bO\u0010-\"\u0004\bP\u0010/R+\u0010\u000f\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bQ\u0010+\u001a\u0004\bR\u0010-\"\u0004\bS\u0010/R+\u0010\u0010\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bR\u0010+\u001a\u0004\bQ\u0010-\"\u0004\bT\u0010/R+\u0010\u0011\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bO\u0010+\u001a\u0004\bN\u0010-\"\u0004\bU\u0010/R+\u0010\u0012\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bL\u0010+\u001a\u0004\bK\u0010-\"\u0004\bV\u0010/R+\u0010\u0013\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bI\u0010+\u001a\u0004\bH\u0010-\"\u0004\bW\u0010/R+\u0010\u0014\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bF\u0010+\u001a\u0004\bE\u0010-\"\u0004\bX\u0010/R+\u0010\u0015\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bC\u0010+\u001a\u0004\bB\u0010-\"\u0004\bY\u0010/R+\u0010\u0016\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b@\u0010+\u001a\u0004\b?\u0010-\"\u0004\bZ\u0010/R+\u0010\u0017\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b=\u0010+\u001a\u0004\b<\u0010-\"\u0004\b[\u0010/R+\u0010\u0018\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b:\u0010+\u001a\u0004\b9\u0010-\"\u0004\b\\\u0010/R+\u0010\u0019\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b7\u0010+\u001a\u0004\b6\u0010-\"\u0004\b]\u0010/R+\u0010\u001a\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b4\u0010+\u001a\u0004\b3\u0010-\"\u0004\b^\u0010/R+\u0010\u001b\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b1\u0010+\u001a\u0004\b_\u0010-\"\u0004\b`\u0010/R+\u0010\u001c\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010+\u001a\u0004\ba\u0010-\"\u0004\bb\u0010/R+\u0010\u001d\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bc\u0010+\u001a\u0004\bd\u0010-\"\u0004\be\u0010/R+\u0010\u001e\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bf\u0010+\u001a\u0004\bg\u0010-\"\u0004\bh\u0010/R+\u0010\u001f\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b_\u0010+\u001a\u0004\bi\u0010-\"\u0004\bj\u0010/R+\u0010 \u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\ba\u0010+\u001a\u0004\bf\u0010-\"\u0004\bk\u0010/R+\u0010!\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bd\u0010+\u001a\u0004\bl\u0010-\"\u0004\bm\u0010/R+\u0010\"\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bg\u0010+\u001a\u0004\bn\u0010-\"\u0004\bo\u0010/R+\u0010#\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bi\u0010+\u001a\u0004\bc\u0010-\"\u0004\bp\u0010/R+\u0010$\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bq\u0010+\u001a\u0004\br\u0010-\"\u0004\bs\u0010/R+\u0010%\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bt\u0010+\u001a\u0004\b*\u0010-\"\u0004\bu\u0010/R+\u0010&\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bv\u0010+\u001a\u0004\b0\u0010-\"\u0004\bw\u0010/¨\u0006x"}, d2 = {"Llr/a;", "", "Lv1/I;", "gray990s", "gray900s", "gray800s", "gray700s", "gray600s", "gray570s", "gray550s", "gray520s", "gray500s", "gray400s", "gray300s", "gray300a", "gray200a", "gray150a", "gray120a", "gray100a", "gray070s", "gray070a", "gray050s", "gray050a", "gray002s", "gray001s", "gray000s", "gray000a", "white000s", "white001s", "white002s", "white003s", "yellow500s", "red500s", "red300a", "red120a", "green500s", "green600s", "blue300s", "blue500s", "<init>", "(JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "<set-?>", "a", "Landroidx/compose/runtime/p0;", "z", "()J", "setGray990s-8_81llA", "(J)V", "b", "y", "setGray900s-8_81llA", "c", "x", "setGray800s-8_81llA", "d", "w", "setGray700s-8_81llA", "e", "v", "setGray600s-8_81llA", "f", "u", "setGray570s-8_81llA", "g", "t", "setGray550s-8_81llA", "h", "s", "setGray520s-8_81llA", "i", "r", "setGray500s-8_81llA", "j", "q", "setGray400s-8_81llA", "k", "p", "setGray300s-8_81llA", "l", "o", "setGray300a-8_81llA", "m", "n", "setGray200a-8_81llA", "setGray150a-8_81llA", "setGray120a-8_81llA", "setGray100a-8_81llA", "setGray070s-8_81llA", "setGray070a-8_81llA", "setGray050s-8_81llA", "setGray050a-8_81llA", "setGray002s-8_81llA", "setGray001s-8_81llA", "setGray000s-8_81llA", "setGray000a-8_81llA", "C", "setWhite000s-8_81llA", "D", "setWhite001s-8_81llA", "A", "E", "setWhite002s-8_81llA", "B", "F", "setWhite003s-8_81llA", "G", "setYellow500s-8_81llA", "setRed500s-8_81llA", "getRed300a-0d7_KjU", "setRed300a-8_81llA", "getRed120a-0d7_KjU", "setRed120a-8_81llA", "setGreen500s-8_81llA", "H", "getGreen600s-0d7_KjU", "setGreen600s-8_81llA", "I", "setBlue300s-8_81llA", "J", "setBlue500s-8_81llA", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public final p0 white002s;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final p0 white003s;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final p0 yellow500s;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final p0 red500s;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final p0 red300a;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final p0 red120a;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final p0 green500s;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final p0 green600s;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final p0 blue300s;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final p0 blue500s;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final p0 gray990s;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final p0 gray900s;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final p0 gray800s;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final p0 gray700s;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final p0 gray600s;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final p0 gray570s;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final p0 gray550s;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final p0 gray520s;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final p0 gray500s;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final p0 gray400s;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final p0 gray300s;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final p0 gray300a;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final p0 gray200a;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final p0 gray150a;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final p0 gray120a;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final p0 gray100a;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final p0 gray070s;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final p0 gray070a;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final p0 gray050s;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final p0 gray050a;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final p0 gray002s;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final p0 gray001s;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final p0 gray000s;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final p0 gray000a;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final p0 white000s;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final p0 white001s;

    public /* synthetic */ a(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36);
    }

    public final long A() {
        return ((I) this.green500s.getValue()).y();
    }

    public final long B() {
        return ((I) this.red500s.getValue()).y();
    }

    public final long C() {
        return ((I) this.white000s.getValue()).y();
    }

    public final long D() {
        return ((I) this.white001s.getValue()).y();
    }

    public final long E() {
        return ((I) this.white002s.getValue()).y();
    }

    public final long F() {
        return ((I) this.white003s.getValue()).y();
    }

    public final long G() {
        return ((I) this.yellow500s.getValue()).y();
    }

    public final long a() {
        return ((I) this.blue300s.getValue()).y();
    }

    public final long b() {
        return ((I) this.blue500s.getValue()).y();
    }

    public final long c() {
        return ((I) this.gray000a.getValue()).y();
    }

    public final long d() {
        return ((I) this.gray000s.getValue()).y();
    }

    public final long e() {
        return ((I) this.gray001s.getValue()).y();
    }

    public final long f() {
        return ((I) this.gray002s.getValue()).y();
    }

    public final long g() {
        return ((I) this.gray050a.getValue()).y();
    }

    public final long h() {
        return ((I) this.gray050s.getValue()).y();
    }

    public final long i() {
        return ((I) this.gray070a.getValue()).y();
    }

    public final long j() {
        return ((I) this.gray070s.getValue()).y();
    }

    public final long k() {
        return ((I) this.gray100a.getValue()).y();
    }

    public final long l() {
        return ((I) this.gray120a.getValue()).y();
    }

    public final long m() {
        return ((I) this.gray150a.getValue()).y();
    }

    public final long n() {
        return ((I) this.gray200a.getValue()).y();
    }

    public final long o() {
        return ((I) this.gray300a.getValue()).y();
    }

    public final long p() {
        return ((I) this.gray300s.getValue()).y();
    }

    public final long q() {
        return ((I) this.gray400s.getValue()).y();
    }

    public final long r() {
        return ((I) this.gray500s.getValue()).y();
    }

    public final long s() {
        return ((I) this.gray520s.getValue()).y();
    }

    public final long t() {
        return ((I) this.gray550s.getValue()).y();
    }

    public final long u() {
        return ((I) this.gray570s.getValue()).y();
    }

    public final long v() {
        return ((I) this.gray600s.getValue()).y();
    }

    public final long w() {
        return ((I) this.gray700s.getValue()).y();
    }

    public final long x() {
        return ((I) this.gray800s.getValue()).y();
    }

    public final long y() {
        return ((I) this.gray900s.getValue()).y();
    }

    public final long z() {
        return ((I) this.gray990s.getValue()).y();
    }

    public a(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36) {
        this.gray990s = j1.j(I.k(j), (i1) null, 2, (Object) null);
        this.gray900s = j1.j(I.k(j2), (i1) null, 2, (Object) null);
        this.gray800s = j1.j(I.k(j3), (i1) null, 2, (Object) null);
        this.gray700s = j1.j(I.k(j4), (i1) null, 2, (Object) null);
        this.gray600s = j1.j(I.k(j5), (i1) null, 2, (Object) null);
        this.gray570s = j1.j(I.k(j6), (i1) null, 2, (Object) null);
        this.gray550s = j1.j(I.k(j7), (i1) null, 2, (Object) null);
        this.gray520s = j1.j(I.k(j8), (i1) null, 2, (Object) null);
        this.gray500s = j1.j(I.k(j9), (i1) null, 2, (Object) null);
        this.gray400s = j1.j(I.k(j10), (i1) null, 2, (Object) null);
        this.gray300s = j1.j(I.k(j11), (i1) null, 2, (Object) null);
        this.gray300a = j1.j(I.k(j12), (i1) null, 2, (Object) null);
        this.gray200a = j1.j(I.k(j13), (i1) null, 2, (Object) null);
        this.gray150a = j1.j(I.k(j14), (i1) null, 2, (Object) null);
        this.gray120a = j1.j(I.k(j15), (i1) null, 2, (Object) null);
        this.gray100a = j1.j(I.k(j16), (i1) null, 2, (Object) null);
        this.gray070s = j1.j(I.k(j17), (i1) null, 2, (Object) null);
        this.gray070a = j1.j(I.k(j18), (i1) null, 2, (Object) null);
        this.gray050s = j1.j(I.k(j19), (i1) null, 2, (Object) null);
        this.gray050a = j1.j(I.k(j20), (i1) null, 2, (Object) null);
        this.gray002s = j1.j(I.k(j21), (i1) null, 2, (Object) null);
        this.gray001s = j1.j(I.k(j22), (i1) null, 2, (Object) null);
        this.gray000s = j1.j(I.k(j23), (i1) null, 2, (Object) null);
        this.gray000a = j1.j(I.k(j24), (i1) null, 2, (Object) null);
        this.white000s = j1.j(I.k(j25), (i1) null, 2, (Object) null);
        this.white001s = j1.j(I.k(j26), (i1) null, 2, (Object) null);
        this.white002s = j1.j(I.k(j27), (i1) null, 2, (Object) null);
        this.white003s = j1.j(I.k(j28), (i1) null, 2, (Object) null);
        this.yellow500s = j1.j(I.k(j29), (i1) null, 2, (Object) null);
        this.red500s = j1.j(I.k(j30), (i1) null, 2, (Object) null);
        this.red300a = j1.j(I.k(j31), (i1) null, 2, (Object) null);
        this.red120a = j1.j(I.k(j32), (i1) null, 2, (Object) null);
        this.green500s = j1.j(I.k(j33), (i1) null, 2, (Object) null);
        this.green600s = j1.j(I.k(j34), (i1) null, 2, (Object) null);
        this.blue300s = j1.j(I.k(j35), (i1) null, 2, (Object) null);
        this.blue500s = j1.j(I.k(j36), (i1) null, 2, (Object) null);
    }
}
