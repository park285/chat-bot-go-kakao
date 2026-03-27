package ry0;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ur.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractMessageParser.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 =2\u00020\u0001:\u0007#\u000f \u00164)%B\u001d\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u0013J\u000f\u0010\u001b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010 \u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\tH\u0002¢\u0006\u0004\b#\u0010$R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010,\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010*R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000e0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010.R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\t0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010.R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00101R(\u00108\u001a\u0004\u0018\u0001022\b\u00103\u001a\u0004\u0018\u0001028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R$\u0010;\u001a\u00020\f2\u0006\u00103\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b'\u0010*\u001a\u0004\b9\u0010:R\u0014\u0010?\u001a\u00020<8$X¤\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0011\u0010@\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b4\u0010:¨\u0006A"}, d2 = {"LUr/a;", "", "", "rawText", "", "parseSmilies", "<init>", "(Ljava/lang/CharSequence;Z)V", "", "LUr/a$f;", "k", "()Ljava/util/List;", "", "index", "LUr/a$b;", "f", "(I)LUr/a$b;", "", "o", "()V", "", "meText", "d", "(Ljava/lang/String;)V", "n", "()LUr/a$b;", "q", "p", "()Z", "m", "(I)Z", "l", "e", "(I)I", "token", "c", "(LUr/a$f;)V", "a", "Ljava/lang/CharSequence;", "h", "()Ljava/lang/CharSequence;", "b", "I", "nextChar", "nextClass", "", "Ljava/util/List;", "parts", "tokens", "Z", "LUr/a$d;", "value", "g", "LUr/a$d;", "getFirstSmiley", "()LUr/a$d;", "firstSmiley", "j", "()I", "smileyCount", "LUr/a$c;", "i", "()LUr/a$c;", "resources", "partCount", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC1076a {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int j = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final CharSequence rawText;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int nextChar;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int nextClass;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final List<b> parts;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final List<f> tokens;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final boolean parseSmilies;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public d firstSmiley;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public int smileyCount;

    /* JADX INFO: renamed from: Ur.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: AbstractMessageParser.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u0014\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"LUr/a$a;", "", "<init>", "()V", "", "c1", "c2", "", "e", "(CC)Z", "ch", "d", "(C)Z", "LUr/a$g;", "input", "LUr/a;", "p", "", "start", "smiley", "f", "(LUr/a$g;LUr/a;IZ)LUr/a$g;", "", "musicNote", "Ljava/lang/String;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean d(char ch) {
            return ch == '(' || ch == ')';
        }

        public final boolean e(char c1, char c2) {
            if (c1 != '$' && c1 != '&' && c1 != '-' && c1 != '/' && c1 != '@' && c1 != '*' && c1 != '+') {
                switch (c1) {
                    case '<':
                    case '=':
                    case '>':
                        break;
                    default:
                        switch (c1) {
                            case '[':
                            case '\\':
                            case ']':
                            case '^':
                                break;
                            default:
                                switch (c1) {
                                    case '|':
                                    case '}':
                                    case '~':
                                        break;
                                    default:
                                        return false;
                                }
                                break;
                        }
                        break;
                }
            }
            if (c2 == '*' || c2 == '/' || c2 == '@' || c2 == '^' || c2 == '~' || c2 == '[' || c2 == '\\') {
                return true;
            }
            switch (c2) {
                case '#':
                case '$':
                case '%':
                    return true;
                default:
                    switch (c2) {
                        case '<':
                        case '=':
                        case '>':
                            return true;
                        default:
                            return false;
                    }
            }
        }

        public final g f(g input, AbstractC1076a p, int start, boolean smiley) {
            g gVar = null;
            while (p.getRawText() != null && start < p.getRawText().length()) {
                if (input != null) {
                    input = input.b(p.getRawText().charAt(start));
                    start++;
                } else {
                    input = null;
                }
                if (input == null) {
                    break;
                }
                if (input.a() && (p.m(start) || (smiley && p.l(start)))) {
                    gVar = input;
                }
            }
            return gVar;
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: Ur.a$b */
    /* JADX INFO: compiled from: AbstractMessageParser.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\rR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0011\u0010\u0016\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"LUr/a$b;", "", "<init>", "()V", "LUr/a$f;", "token", "", "a", "(LUr/a$f;)V", "", "meText", "d", "(Ljava/lang/String;)V", "Ljava/lang/String;", "Ljava/util/ArrayList;", "b", "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "tokens", "", "c", "()Z", "isMedia", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public String meText;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final ArrayList<f> tokens = new ArrayList<>();

        public final void a(f token) {
            Intrinsics.j(token, "token");
            if (c()) {
                throw new AssertionError("media ");
            }
            this.tokens.add(token);
        }

        public final ArrayList<f> b() {
            return this.tokens;
        }

        public final boolean c() {
            return this.tokens.size() == 1 && this.tokens.get(0).d();
        }

        public final void d(String meText) {
            this.meText = meText;
        }
    }

    /* JADX INFO: renamed from: Ur.a$c */
    /* JADX INFO: compiled from: AbstractMessageParser.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"LUr/a$c;", "", "LUr/a$g;", "a", "()LUr/a$g;", "smileys", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface c {
        g a();
    }

    /* JADX INFO: renamed from: Ur.a$d */
    /* JADX INFO: compiled from: AbstractMessageParser.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\t\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"LUr/a$d;", "LUr/a$f;", "", "text", "<init>", "(Ljava/lang/String;)V", "", "c", "()Z", "isHtml", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends f {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(f.EnumC0177a.SMILEY, str);
            Intrinsics.j(str, "text");
        }

        @Override // ry0.AbstractC1076a.f
        public boolean c() {
            return false;
        }
    }

    /* JADX INFO: renamed from: Ur.a$e */
    /* JADX INFO: compiled from: AbstractMessageParser.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\t\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"LUr/a$e;", "LUr/a$f;", "", "text", "<init>", "(Ljava/lang/CharSequence;)V", "", "c", "()Z", "isHtml", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e extends f {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(CharSequence charSequence) {
            super(f.EnumC0177a.TEXT, charSequence);
            Intrinsics.j(charSequence, "text");
        }

        @Override // ry0.AbstractC1076a.f
        public boolean c() {
            return false;
        }
    }

    /* JADX INFO: renamed from: Ur.a$f */
    /* JADX INFO: compiled from: AbstractMessageParser.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b'\u0018\u00002\u00020\u0001:\u0001\rB\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\r\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0019\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018¨\u0006\u001c"}, d2 = {"LUr/a$f;", "", "LUr/a$f$a;", "type", "", "rawText", "<init>", "(LUr/a$f$a;Ljava/lang/CharSequence;)V", "", "caps", "", "e", "(Z)Ljava/lang/String;", "a", "LUr/a$f$a;", "b", "()LUr/a$f$a;", "setType", "(LUr/a$f$a;)V", "Ljava/lang/CharSequence;", "()Ljava/lang/CharSequence;", "setRawText", "(Ljava/lang/CharSequence;)V", "d", "()Z", "isMedia", "c", "isHtml", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class f {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public EnumC0177a type;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public CharSequence rawText;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: renamed from: Ur.a$f$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractMessageParser.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"LUr/a$f$a;", "", "", "stringRep", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "TEXT", "SMILEY", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class EnumC0177a {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ EnumC0177a[] $VALUES;
            private final String stringRep;
            public static final EnumC0177a TEXT = new EnumC0177a("TEXT", 0, "text");
            public static final EnumC0177a SMILEY = new EnumC0177a("SMILEY", 1, "e");

            private static final /* synthetic */ EnumC0177a[] $values() {
                return new EnumC0177a[]{TEXT, SMILEY};
            }

            static {
                EnumC0177a[] enumC0177aArr$values = $values();
                $VALUES = enumC0177aArr$values;
                $ENTRIES = EnumEntriesKt.a(enumC0177aArr$values);
            }

            private EnumC0177a(String str, int i, String str2) {
                this.stringRep = str2;
            }

            public static EnumEntries<EnumC0177a> getEntries() {
                return $ENTRIES;
            }

            public static EnumC0177a valueOf(String str) {
                return (EnumC0177a) Enum.valueOf(EnumC0177a.class, str);
            }

            public static EnumC0177a[] values() {
                return (EnumC0177a[]) $VALUES.clone();
            }

            @Override // java.lang.Enum
            public String toString() {
                return this.stringRep;
            }
        }

        public f(EnumC0177a enumC0177a, CharSequence charSequence) {
            Intrinsics.j(enumC0177a, "type");
            Intrinsics.j(charSequence, "rawText");
            this.type = enumC0177a;
            this.rawText = charSequence;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final CharSequence getRawText() {
            return this.rawText;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final EnumC0177a getType() {
            return this.type;
        }

        public abstract boolean c();

        public final boolean d() {
            return false;
        }

        public final String e(boolean caps) {
            throw new AssertionError("not html");
        }
    }

    /* JADX INFO: renamed from: Ur.a$g */
    /* JADX INFO: compiled from: AbstractMessageParser.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0007B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\u00002\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00000\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012R$\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0005¨\u0006\u0017"}, d2 = {"LUr/a$g;", "", "", "text", "<init>", "(Ljava/lang/String;)V", "", "a", "()Z", "", "ch", "b", "(C)LUr/a$g;", "c", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "Ljava/util/HashMap;", "Ljava/util/HashMap;", "children", "getValue", "e", "value", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int e = 8;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String text;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final HashMap<Character, g> children;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public String value;

        /* JADX INFO: renamed from: Ur.a$g$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: AbstractMessageParser.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"LUr/a$g$a;", "", "<init>", "()V", "LUr/a$g;", "root", "", "str", "value", "", "a", "(LUr/a$g;Ljava/lang/String;Ljava/lang/String;)V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final void a(g root, String str, String value) {
                Intrinsics.j(root, "root");
                Intrinsics.j(str, "str");
                for (int i = 0; i < str.length(); i++) {
                    root = root.c(str.charAt(i));
                }
                root.e(value);
            }

            public Companion() {
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        @JvmOverloads
        public g() {
            String str = null;
            this(str, 1, str);
        }

        public final boolean a() {
            return this.value != null;
        }

        public final g b(char ch) {
            return this.children.get(Character.valueOf(ch));
        }

        public final g c(char ch) {
            Character chValueOf = Character.valueOf(ch);
            g gVar = this.children.get(chValueOf);
            if (gVar != null) {
                return gVar;
            }
            g gVar2 = new g(this.text + ch);
            this.children.put(chValueOf, gVar2);
            return gVar2;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final void e(String str) {
            this.value = str;
        }

        @JvmOverloads
        public g(String str) {
            Intrinsics.j(str, "text");
            this.text = str;
            this.children = new HashMap<>();
        }

        public /* synthetic */ g(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str);
        }
    }

    @JvmOverloads
    public AbstractC1076a(CharSequence charSequence, boolean z) {
        this.rawText = charSequence;
        this.nextClass = 10;
        this.parts = new ArrayList();
        this.tokens = new ArrayList();
        this.parseSmilies = z;
    }

    public final void c(f token) {
        this.tokens.add(token);
    }

    public final void d(String meText) {
        for (f fVar : this.tokens) {
            if (fVar.d() || this.parts.size() == 0 || n().c()) {
                this.parts.add(new b());
            }
            n().a(fVar);
        }
        if (this.parts.size() > 0) {
            this.parts.get(0).d(meText);
        }
    }

    public final int e(int index) {
        CharSequence charSequence;
        if (index < 0 || (charSequence = this.rawText) == null || charSequence.length() <= index) {
            return 0;
        }
        char cCharAt = this.rawText.charAt(index);
        if (Character.isWhitespace(cCharAt)) {
            return 1;
        }
        if (Character.isLetter(cCharAt)) {
            return 2;
        }
        if (Character.isDigit(cCharAt)) {
            return 3;
        }
        if (!INSTANCE.d(cCharAt)) {
            return 4;
        }
        int i = this.nextClass + 1;
        this.nextClass = i;
        return i;
    }

    public final b f(int index) {
        return this.parts.get(index);
    }

    public final int g() {
        return this.parts.size();
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final CharSequence getRawText() {
        return this.rawText;
    }

    public abstract c i();

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getSmileyCount() {
        return this.smileyCount;
    }

    public final List<f> k() {
        return this.tokens;
    }

    public final boolean l(int index) {
        CharSequence charSequence = this.rawText;
        return charSequence != null && index > 0 && index < charSequence.length() && INSTANCE.e(this.rawText.charAt(index + (-1)), this.rawText.charAt(index));
    }

    public final boolean m(int index) {
        return e(index + (-1)) != e(index);
    }

    public final b n() {
        return this.parts.get(r1.size() - 1);
    }

    public final void o() {
        if (this.rawText == null) {
            return;
        }
        int i = 0;
        loop0: while (true) {
            boolean z = false;
            while (this.nextChar < this.rawText.length()) {
                if (!m(this.nextChar) && (!z || !l(this.nextChar))) {
                    break loop0;
                } else if (p()) {
                    z = true;
                }
            }
            while (i < this.tokens.size()) {
                if (this.tokens.get(i).c() && this.tokens.get(i).e(true).length() == 0) {
                    this.tokens.remove(i);
                    i--;
                }
                i++;
            }
            d(null);
            return;
            q();
        }
        throw new AssertionError("last chunk did not end at word break");
    }

    public final boolean p() {
        g gVarF;
        if (!this.parseSmilies || (gVarF = INSTANCE.f(i().a(), this, this.nextChar, true)) == null) {
            return false;
        }
        int iE = e(this.nextChar);
        int iE2 = e(this.nextChar + gVarF.getText().length());
        if ((iE == 2 || iE == 3) && (iE2 == 2 || iE2 == 3)) {
            return false;
        }
        this.smileyCount++;
        d dVar = new d(gVarF.getText());
        if (this.firstSmiley == null) {
            this.firstSmiley = dVar;
        }
        c(dVar);
        this.nextChar += gVarF.getText().length();
        return true;
    }

    public final void q() {
        int i = this.nextChar;
        if (this.rawText == null) {
            return;
        }
        do {
            CharSequence charSequence = this.rawText;
            int i2 = this.nextChar;
            this.nextChar = i2 + 1;
            charSequence.charAt(i2);
        } while (!m(this.nextChar));
        c(new e(this.rawText.subSequence(i, this.nextChar)));
    }

    public /* synthetic */ AbstractC1076a(CharSequence charSequence, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(charSequence, (i & 2) != 0 ? true : z);
    }
}
