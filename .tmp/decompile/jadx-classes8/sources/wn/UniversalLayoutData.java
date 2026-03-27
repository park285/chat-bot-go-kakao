package wn;

import L7.k;
import L7.l;
import L7.r;
import L7.s;
import L7.u;
import L7.v;
import iq.EnumC2825b;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: wn.f, reason: from toString */
/* JADX INFO: compiled from: UniversalLayoutData.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\bL\b\u0087\b\u0018\u00002\u00020\u0001Bõ\u0003\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\u0016\b\u0002\u0010%\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020!\u0018\u00010#\u0012\u0016\b\u0002\u0010&\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020!\u0018\u00010#\u0012\u0016\b\u0002\u0010'\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020!\u0018\u00010#\u0012\u0016\b\u0002\u0010(\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020!\u0018\u00010#\u0012\u0016\b\u0002\u0010*\u001a\u0010\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020!\u0018\u00010#\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010/\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010/\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b9\u0010:J\u0080\u0004\u0010;\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\u0016\b\u0002\u0010%\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020!\u0018\u00010#2\u0016\b\u0002\u0010&\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020!\u0018\u00010#2\u0016\b\u0002\u0010'\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020!\u0018\u00010#2\u0016\b\u0002\u0010(\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020!\u0018\u00010#2\u0016\b\u0002\u0010*\u001a\u0010\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020!\u0018\u00010#2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u00100\u001a\u0004\u0018\u00010/2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u00103\u001a\u0004\u0018\u00010/2\n\b\u0002\u00104\u001a\u0004\u0018\u00010!2\n\b\u0002\u00105\u001a\u0004\u0018\u00010!2\n\b\u0002\u00106\u001a\u0004\u0018\u00010!2\n\b\u0002\u00107\u001a\u0004\u0018\u00010!2\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u001dHÆ\u0001¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b=\u0010>J\u0010\u0010@\u001a\u00020?HÖ\u0001¢\u0006\u0004\b@\u0010AJ\u001a\u0010C\u001a\u00020/2\b\u0010B\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bC\u0010DR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b;\u0010E\u001a\u0004\bF\u0010>R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bG\u0010E\u001a\u0004\bH\u0010>R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bS\u0010a\u001a\u0004\bI\u0010bR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bW\u0010a\u001a\u0004\bM\u0010bR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bc\u0010a\u001a\u0004\bQ\u0010bR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b[\u0010l\u001a\u0004\bm\u0010nR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bc\u0010qR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bd\u0010tR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\bj\u0010s\u001a\u0004\bo\u0010tR\u0019\u0010 \u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\bu\u0010s\u001a\u0004\br\u0010tR\u0019\u0010\"\u001a\u0004\u0018\u00010!8\u0006¢\u0006\f\n\u0004\bv\u0010w\u001a\u0004\bh\u0010xR%\u0010%\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020!\u0018\u00010#8\u0006¢\u0006\f\n\u0004\by\u0010z\u001a\u0004\b{\u0010|R%\u0010&\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020!\u0018\u00010#8\u0006¢\u0006\f\n\u0004\b}\u0010z\u001a\u0004\b~\u0010|R%\u0010'\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020!\u0018\u00010#8\u0006¢\u0006\f\n\u0004\bF\u0010z\u001a\u0004\b\u007f\u0010|R%\u0010(\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020!\u0018\u00010#8\u0006¢\u0006\f\n\u0004\b_\u0010z\u001a\u0004\bY\u0010|R%\u0010*\u001a\u0010\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020!\u0018\u00010#8\u0006¢\u0006\f\n\u0004\b~\u0010z\u001a\u0004\bu\u0010|R\u001c\u0010,\u001a\u0004\u0018\u00010+8\u0006¢\u0006\u000f\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0005\b]\u0010\u0082\u0001R\u001b\u0010-\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010E\u001a\u0005\b\u0084\u0001\u0010>R\u001b\u0010.\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\u000e\n\u0005\b\u0085\u0001\u0010s\u001a\u0005\b\u0086\u0001\u0010tR\u001d\u00100\u001a\u0004\u0018\u00010/8\u0006¢\u0006\u0010\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0019\u00101\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bm\u0010E\u001a\u0004\bv\u0010>R\u0019\u00102\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b\u007f\u0010s\u001a\u0004\b}\u0010tR\u001b\u00103\u001a\u0004\u0018\u00010/8\u0006¢\u0006\u000e\n\u0005\b{\u0010\u0088\u0001\u001a\u0005\by\u0010\u008a\u0001R\u001a\u00104\u001a\u0004\u0018\u00010!8\u0006¢\u0006\r\n\u0004\bf\u0010w\u001a\u0005\b\u0087\u0001\u0010xR\u001a\u00105\u001a\u0004\u0018\u00010!8\u0006¢\u0006\r\n\u0004\bO\u0010w\u001a\u0005\b\u0085\u0001\u0010xR\u001a\u00106\u001a\u0004\u0018\u00010!8\u0006¢\u0006\r\n\u0004\bH\u0010w\u001a\u0005\b\u0083\u0001\u0010xR\u001a\u00107\u001a\u0004\u0018\u00010!8\u0006¢\u0006\r\n\u0004\bK\u0010w\u001a\u0005\b\u0080\u0001\u0010xR\u001a\u00108\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\r\n\u0005\b\u0084\u0001\u0010s\u001a\u0004\bU\u0010t¨\u0006\u008b\u0001"}, d2 = {"Lwn/f;", "", "", "id", "type", "Lwn/b;", "value", "Lwn/g;", "style", "", "children", "LL7/g;", "direction", "LL7/j;", "flexDirection", "LL7/l;", "justifyContent", "LL7/a;", "alignContent", "alignItems", "alignSelf", "LL7/s;", "positionType", "LL7/v;", "flexWrap", "LL7/r;", "overflow", "LL7/h;", "display", "", "flex", "flexGrow", "flexShrink", "LL7/u;", "flexBasis", "", "LL7/i;", "position", "margin", "padding", "border", "LL7/k;", "gap", "LL7/b;", "boxSizing", "width", "widthPercent", "", "widthAuto", "height", "heightPercent", "heightAuto", "minWidth", "minHeight", "maxWidth", "maxHeight", "aspectRatio", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lwn/b;Lwn/g;Ljava/util/List;LL7/g;LL7/j;LL7/l;LL7/a;LL7/a;LL7/a;LL7/s;LL7/v;LL7/r;LL7/h;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;LL7/u;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;LL7/b;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Boolean;LL7/u;LL7/u;LL7/u;LL7/u;Ljava/lang/Float;)V", "a", "(Ljava/lang/String;Ljava/lang/String;Lwn/b;Lwn/g;Ljava/util/List;LL7/g;LL7/j;LL7/l;LL7/a;LL7/a;LL7/a;LL7/s;LL7/v;LL7/r;LL7/h;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;LL7/u;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;LL7/b;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Boolean;LL7/u;LL7/u;LL7/u;LL7/u;Ljava/lang/Float;)Lwn/f;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "v", "b", "H", "c", "Lwn/b;", "I", "()Lwn/b;", "d", "Lwn/g;", "G", "()Lwn/g;", "e", "Ljava/util/List;", "i", "()Ljava/util/List;", "f", "LL7/g;", "j", "()LL7/g;", "g", "LL7/j;", "n", "()LL7/j;", "h", "LL7/l;", "w", "()LL7/l;", "LL7/a;", "()LL7/a;", "k", "l", "LL7/s;", "F", "()LL7/s;", "m", "LL7/v;", "q", "()LL7/v;", "LL7/r;", "C", "()LL7/r;", "o", "LL7/h;", "()LL7/h;", "p", "Ljava/lang/Float;", "()Ljava/lang/Float;", "r", "s", "LL7/u;", "()LL7/u;", "t", "Ljava/util/Map;", "E", "()Ljava/util/Map;", "u", "x", "D", "y", "LL7/b;", "()LL7/b;", "z", "J", "A", "L", "B", "Ljava/lang/Boolean;", "K", "()Ljava/lang/Boolean;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UniversalLayoutData {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata and from toString */
    public final Float widthPercent;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata and from toString */
    public final Boolean widthAuto;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    public final String height;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    public final Float heightPercent;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    public final Boolean heightAuto;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
    public final u minWidth;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata and from toString */
    public final u minHeight;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata and from toString */
    public final u maxWidth;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata and from toString */
    public final u maxHeight;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata and from toString */
    public final Float aspectRatio;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final UniversalContentData value;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final UniversalStyleData style;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final List<UniversalLayoutData> children;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final L7.g direction;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final L7.j flexDirection;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final l justifyContent;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final L7.a alignContent;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final L7.a alignItems;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final L7.a alignSelf;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final s positionType;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final v flexWrap;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public final r overflow;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public final L7.h display;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public final Float flex;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    public final Float flexGrow;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    public final Float flexShrink;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    public final u flexBasis;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    public final Map<L7.i, u> position;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
    public final Map<L7.i, u> margin;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
    public final Map<L7.i, u> padding;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
    public final Map<L7.i, u> border;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata and from toString */
    public final Map<k, u> gap;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata and from toString */
    public final L7.b boxSizing;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata and from toString */
    public final String width;

    public UniversalLayoutData(String str, String str2, UniversalContentData universalContentData, UniversalStyleData universalStyleData, List<UniversalLayoutData> list, L7.g gVar, L7.j jVar, l lVar, L7.a aVar, L7.a aVar2, L7.a aVar3, s sVar, v vVar, r rVar, L7.h hVar, Float f, Float f2, Float f3, u uVar, Map<L7.i, ? extends u> map, Map<L7.i, ? extends u> map2, Map<L7.i, ? extends u> map3, Map<L7.i, ? extends u> map4, Map<k, ? extends u> map5, L7.b bVar, String str3, Float f4, Boolean bool, String str4, Float f5, Boolean bool2, u uVar2, u uVar3, u uVar4, u uVar5, Float f6) {
        Intrinsics.j(str2, "type");
        this.id = str;
        this.type = str2;
        this.value = universalContentData;
        this.style = universalStyleData;
        this.children = list;
        this.direction = gVar;
        this.flexDirection = jVar;
        this.justifyContent = lVar;
        this.alignContent = aVar;
        this.alignItems = aVar2;
        this.alignSelf = aVar3;
        this.positionType = sVar;
        this.flexWrap = vVar;
        this.overflow = rVar;
        this.display = hVar;
        this.flex = f;
        this.flexGrow = f2;
        this.flexShrink = f3;
        this.flexBasis = uVar;
        this.position = map;
        this.margin = map2;
        this.padding = map3;
        this.border = map4;
        this.gap = map5;
        this.boxSizing = bVar;
        this.width = str3;
        this.widthPercent = f4;
        this.widthAuto = bool;
        this.height = str4;
        this.heightPercent = f5;
        this.heightAuto = bool2;
        this.minWidth = uVar2;
        this.minHeight = uVar3;
        this.maxWidth = uVar4;
        this.maxHeight = uVar5;
        this.aspectRatio = f6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UniversalLayoutData b(UniversalLayoutData universalLayoutData, String str, String str2, UniversalContentData universalContentData, UniversalStyleData universalStyleData, List list, L7.g gVar, L7.j jVar, l lVar, L7.a aVar, L7.a aVar2, L7.a aVar3, s sVar, v vVar, r rVar, L7.h hVar, Float f, Float f2, Float f3, u uVar, Map map, Map map2, Map map3, Map map4, Map map5, L7.b bVar, String str3, Float f4, Boolean bool, String str4, Float f5, Boolean bool2, u uVar2, u uVar3, u uVar4, u uVar5, Float f6, int i, int i2, Object obj) {
        Float f7;
        u uVar6;
        Map map6;
        Map map7;
        Map map8;
        Map map9;
        Map map10;
        L7.b bVar2;
        String str5;
        Float f8;
        Boolean bool3;
        String str6;
        Float f9;
        Boolean bool4;
        u uVar7;
        u uVar8;
        u uVar9;
        L7.h hVar2;
        List list2;
        L7.g gVar2;
        L7.j jVar2;
        l lVar2;
        L7.a aVar4;
        L7.a aVar5;
        L7.a aVar6;
        s sVar2;
        v vVar2;
        r rVar2;
        Float f10;
        Float f11;
        Float f12;
        u uVar10;
        String str7;
        UniversalContentData universalContentData2;
        UniversalStyleData universalStyleData2;
        String str8 = (i & 1) != 0 ? universalLayoutData.id : str;
        String str9 = (i & 2) != 0 ? universalLayoutData.type : str2;
        UniversalContentData universalContentData3 = (i & 4) != 0 ? universalLayoutData.value : universalContentData;
        UniversalStyleData universalStyleData3 = (i & 8) != 0 ? universalLayoutData.style : universalStyleData;
        List list3 = (i & 16) != 0 ? universalLayoutData.children : list;
        L7.g gVar3 = (i & 32) != 0 ? universalLayoutData.direction : gVar;
        L7.j jVar3 = (i & 64) != 0 ? universalLayoutData.flexDirection : jVar;
        l lVar3 = (i & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? universalLayoutData.justifyContent : lVar;
        L7.a aVar7 = (i & 256) != 0 ? universalLayoutData.alignContent : aVar;
        L7.a aVar8 = (i & 512) != 0 ? universalLayoutData.alignItems : aVar2;
        L7.a aVar9 = (i & 1024) != 0 ? universalLayoutData.alignSelf : aVar3;
        s sVar3 = (i & 2048) != 0 ? universalLayoutData.positionType : sVar;
        v vVar3 = (i & 4096) != 0 ? universalLayoutData.flexWrap : vVar;
        r rVar3 = (i & 8192) != 0 ? universalLayoutData.overflow : rVar;
        String str10 = str8;
        L7.h hVar3 = (i & Op.c.DELETED_ALL_CHAT_TYPE) != 0 ? universalLayoutData.display : hVar;
        Float f13 = (i & Op.c.OPENLINK_ILLEGAL_BLIND) != 0 ? universalLayoutData.flex : f;
        Float f14 = (i & 65536) != 0 ? universalLayoutData.flexGrow : f2;
        Float f15 = (i & 131072) != 0 ? universalLayoutData.flexShrink : f3;
        u uVar11 = (i & 262144) != 0 ? universalLayoutData.flexBasis : uVar;
        Map map11 = (i & 524288) != 0 ? universalLayoutData.position : map;
        Map map12 = (i & 1048576) != 0 ? universalLayoutData.margin : map2;
        Map map13 = (i & 2097152) != 0 ? universalLayoutData.padding : map3;
        Map map14 = (i & 4194304) != 0 ? universalLayoutData.border : map4;
        Map map15 = (i & 8388608) != 0 ? universalLayoutData.gap : map5;
        L7.b bVar3 = (i & 16777216) != 0 ? universalLayoutData.boxSizing : bVar;
        String str11 = (i & 33554432) != 0 ? universalLayoutData.width : str3;
        Float f16 = (i & 67108864) != 0 ? universalLayoutData.widthPercent : f4;
        Boolean bool5 = (i & 134217728) != 0 ? universalLayoutData.widthAuto : bool;
        String str12 = (i & Op.c.SECRET_CHAT_TYPE) != 0 ? universalLayoutData.height : str4;
        Float f17 = (i & 536870912) != 0 ? universalLayoutData.heightPercent : f5;
        Boolean bool6 = (i & 1073741824) != 0 ? universalLayoutData.heightAuto : bool2;
        u uVar12 = (i & Integer.MIN_VALUE) != 0 ? universalLayoutData.minWidth : uVar2;
        u uVar13 = (i2 & 1) != 0 ? universalLayoutData.minHeight : uVar3;
        u uVar14 = (i2 & 2) != 0 ? universalLayoutData.maxWidth : uVar4;
        u uVar15 = (i2 & 4) != 0 ? universalLayoutData.maxHeight : uVar5;
        if ((i2 & 8) != 0) {
            uVar6 = uVar15;
            f7 = universalLayoutData.aspectRatio;
            map7 = map12;
            map8 = map13;
            map9 = map14;
            map10 = map15;
            bVar2 = bVar3;
            str5 = str11;
            f8 = f16;
            bool3 = bool5;
            str6 = str12;
            f9 = f17;
            bool4 = bool6;
            uVar7 = uVar12;
            uVar8 = uVar13;
            uVar9 = uVar14;
            hVar2 = hVar3;
            gVar2 = gVar3;
            jVar2 = jVar3;
            lVar2 = lVar3;
            aVar4 = aVar7;
            aVar5 = aVar8;
            aVar6 = aVar9;
            sVar2 = sVar3;
            vVar2 = vVar3;
            rVar2 = rVar3;
            f10 = f13;
            f11 = f14;
            f12 = f15;
            uVar10 = uVar11;
            map6 = map11;
            str7 = str9;
            universalContentData2 = universalContentData3;
            universalStyleData2 = universalStyleData3;
            list2 = list3;
        } else {
            f7 = f6;
            uVar6 = uVar15;
            map6 = map11;
            map7 = map12;
            map8 = map13;
            map9 = map14;
            map10 = map15;
            bVar2 = bVar3;
            str5 = str11;
            f8 = f16;
            bool3 = bool5;
            str6 = str12;
            f9 = f17;
            bool4 = bool6;
            uVar7 = uVar12;
            uVar8 = uVar13;
            uVar9 = uVar14;
            hVar2 = hVar3;
            list2 = list3;
            gVar2 = gVar3;
            jVar2 = jVar3;
            lVar2 = lVar3;
            aVar4 = aVar7;
            aVar5 = aVar8;
            aVar6 = aVar9;
            sVar2 = sVar3;
            vVar2 = vVar3;
            rVar2 = rVar3;
            f10 = f13;
            f11 = f14;
            f12 = f15;
            uVar10 = uVar11;
            str7 = str9;
            universalContentData2 = universalContentData3;
            universalStyleData2 = universalStyleData3;
        }
        return universalLayoutData.a(str10, str7, universalContentData2, universalStyleData2, list2, gVar2, jVar2, lVar2, aVar4, aVar5, aVar6, sVar2, vVar2, rVar2, hVar2, f10, f11, f12, uVar10, map6, map7, map8, map9, map10, bVar2, str5, f8, bool3, str6, f9, bool4, uVar7, uVar8, uVar9, uVar6, f7);
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final u getMinHeight() {
        return this.minHeight;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final u getMinWidth() {
        return this.minWidth;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final r getOverflow() {
        return this.overflow;
    }

    public final Map<L7.i, u> D() {
        return this.padding;
    }

    public final Map<L7.i, u> E() {
        return this.position;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final s getPositionType() {
        return this.positionType;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final UniversalStyleData getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final UniversalContentData getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final String getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final Boolean getWidthAuto() {
        return this.widthAuto;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final Float getWidthPercent() {
        return this.widthPercent;
    }

    public final UniversalLayoutData a(String id, String type, UniversalContentData value, UniversalStyleData style, List<UniversalLayoutData> children, L7.g direction, L7.j flexDirection, l justifyContent, L7.a alignContent, L7.a alignItems, L7.a alignSelf, s positionType, v flexWrap, r overflow, L7.h display, Float flex, Float flexGrow, Float flexShrink, u flexBasis, Map<L7.i, ? extends u> position, Map<L7.i, ? extends u> margin, Map<L7.i, ? extends u> padding, Map<L7.i, ? extends u> border, Map<k, ? extends u> gap, L7.b boxSizing, String width, Float widthPercent, Boolean widthAuto, String height, Float heightPercent, Boolean heightAuto, u minWidth, u minHeight, u maxWidth, u maxHeight, Float aspectRatio) {
        Intrinsics.j(type, "type");
        return new UniversalLayoutData(id, type, value, style, children, direction, flexDirection, justifyContent, alignContent, alignItems, alignSelf, positionType, flexWrap, overflow, display, flex, flexGrow, flexShrink, flexBasis, position, margin, padding, border, gap, boxSizing, width, widthPercent, widthAuto, height, heightPercent, heightAuto, minWidth, minHeight, maxWidth, maxHeight, aspectRatio);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final L7.a getAlignContent() {
        return this.alignContent;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final L7.a getAlignItems() {
        return this.alignItems;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final L7.a getAlignSelf() {
        return this.alignSelf;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalLayoutData)) {
            return false;
        }
        UniversalLayoutData universalLayoutData = (UniversalLayoutData) other;
        return Intrinsics.e(this.id, universalLayoutData.id) && Intrinsics.e(this.type, universalLayoutData.type) && Intrinsics.e(this.value, universalLayoutData.value) && Intrinsics.e(this.style, universalLayoutData.style) && Intrinsics.e(this.children, universalLayoutData.children) && this.direction == universalLayoutData.direction && this.flexDirection == universalLayoutData.flexDirection && this.justifyContent == universalLayoutData.justifyContent && this.alignContent == universalLayoutData.alignContent && this.alignItems == universalLayoutData.alignItems && this.alignSelf == universalLayoutData.alignSelf && this.positionType == universalLayoutData.positionType && this.flexWrap == universalLayoutData.flexWrap && this.overflow == universalLayoutData.overflow && this.display == universalLayoutData.display && Intrinsics.e(this.flex, universalLayoutData.flex) && Intrinsics.e(this.flexGrow, universalLayoutData.flexGrow) && Intrinsics.e(this.flexShrink, universalLayoutData.flexShrink) && Intrinsics.e(this.flexBasis, universalLayoutData.flexBasis) && Intrinsics.e(this.position, universalLayoutData.position) && Intrinsics.e(this.margin, universalLayoutData.margin) && Intrinsics.e(this.padding, universalLayoutData.padding) && Intrinsics.e(this.border, universalLayoutData.border) && Intrinsics.e(this.gap, universalLayoutData.gap) && this.boxSizing == universalLayoutData.boxSizing && Intrinsics.e(this.width, universalLayoutData.width) && Intrinsics.e(this.widthPercent, universalLayoutData.widthPercent) && Intrinsics.e(this.widthAuto, universalLayoutData.widthAuto) && Intrinsics.e(this.height, universalLayoutData.height) && Intrinsics.e(this.heightPercent, universalLayoutData.heightPercent) && Intrinsics.e(this.heightAuto, universalLayoutData.heightAuto) && Intrinsics.e(this.minWidth, universalLayoutData.minWidth) && Intrinsics.e(this.minHeight, universalLayoutData.minHeight) && Intrinsics.e(this.maxWidth, universalLayoutData.maxWidth) && Intrinsics.e(this.maxHeight, universalLayoutData.maxHeight) && Intrinsics.e(this.aspectRatio, universalLayoutData.aspectRatio);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Float getAspectRatio() {
        return this.aspectRatio;
    }

    public final Map<L7.i, u> g() {
        return this.border;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final L7.b getBoxSizing() {
        return this.boxSizing;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.type.hashCode()) * 31;
        UniversalContentData universalContentData = this.value;
        int iHashCode2 = (iHashCode + (universalContentData == null ? 0 : universalContentData.hashCode())) * 31;
        UniversalStyleData universalStyleData = this.style;
        int iHashCode3 = (iHashCode2 + (universalStyleData == null ? 0 : universalStyleData.hashCode())) * 31;
        List<UniversalLayoutData> list = this.children;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        L7.g gVar = this.direction;
        int iHashCode5 = (iHashCode4 + (gVar == null ? 0 : gVar.hashCode())) * 31;
        L7.j jVar = this.flexDirection;
        int iHashCode6 = (iHashCode5 + (jVar == null ? 0 : jVar.hashCode())) * 31;
        l lVar = this.justifyContent;
        int iHashCode7 = (iHashCode6 + (lVar == null ? 0 : lVar.hashCode())) * 31;
        L7.a aVar = this.alignContent;
        int iHashCode8 = (iHashCode7 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        L7.a aVar2 = this.alignItems;
        int iHashCode9 = (iHashCode8 + (aVar2 == null ? 0 : aVar2.hashCode())) * 31;
        L7.a aVar3 = this.alignSelf;
        int iHashCode10 = (iHashCode9 + (aVar3 == null ? 0 : aVar3.hashCode())) * 31;
        s sVar = this.positionType;
        int iHashCode11 = (iHashCode10 + (sVar == null ? 0 : sVar.hashCode())) * 31;
        v vVar = this.flexWrap;
        int iHashCode12 = (iHashCode11 + (vVar == null ? 0 : vVar.hashCode())) * 31;
        r rVar = this.overflow;
        int iHashCode13 = (iHashCode12 + (rVar == null ? 0 : rVar.hashCode())) * 31;
        L7.h hVar = this.display;
        int iHashCode14 = (iHashCode13 + (hVar == null ? 0 : hVar.hashCode())) * 31;
        Float f = this.flex;
        int iHashCode15 = (iHashCode14 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.flexGrow;
        int iHashCode16 = (iHashCode15 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.flexShrink;
        int iHashCode17 = (iHashCode16 + (f3 == null ? 0 : f3.hashCode())) * 31;
        u uVar = this.flexBasis;
        int iHashCode18 = (iHashCode17 + (uVar == null ? 0 : uVar.hashCode())) * 31;
        Map<L7.i, u> map = this.position;
        int iHashCode19 = (iHashCode18 + (map == null ? 0 : map.hashCode())) * 31;
        Map<L7.i, u> map2 = this.margin;
        int iHashCode20 = (iHashCode19 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<L7.i, u> map3 = this.padding;
        int iHashCode21 = (iHashCode20 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Map<L7.i, u> map4 = this.border;
        int iHashCode22 = (iHashCode21 + (map4 == null ? 0 : map4.hashCode())) * 31;
        Map<k, u> map5 = this.gap;
        int iHashCode23 = (iHashCode22 + (map5 == null ? 0 : map5.hashCode())) * 31;
        L7.b bVar = this.boxSizing;
        int iHashCode24 = (iHashCode23 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        String str2 = this.width;
        int iHashCode25 = (iHashCode24 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f4 = this.widthPercent;
        int iHashCode26 = (iHashCode25 + (f4 == null ? 0 : f4.hashCode())) * 31;
        Boolean bool = this.widthAuto;
        int iHashCode27 = (iHashCode26 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.height;
        int iHashCode28 = (iHashCode27 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Float f5 = this.heightPercent;
        int iHashCode29 = (iHashCode28 + (f5 == null ? 0 : f5.hashCode())) * 31;
        Boolean bool2 = this.heightAuto;
        int iHashCode30 = (iHashCode29 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        u uVar2 = this.minWidth;
        int iHashCode31 = (iHashCode30 + (uVar2 == null ? 0 : uVar2.hashCode())) * 31;
        u uVar3 = this.minHeight;
        int iHashCode32 = (iHashCode31 + (uVar3 == null ? 0 : uVar3.hashCode())) * 31;
        u uVar4 = this.maxWidth;
        int iHashCode33 = (iHashCode32 + (uVar4 == null ? 0 : uVar4.hashCode())) * 31;
        u uVar5 = this.maxHeight;
        int iHashCode34 = (iHashCode33 + (uVar5 == null ? 0 : uVar5.hashCode())) * 31;
        Float f6 = this.aspectRatio;
        return iHashCode34 + (f6 != null ? f6.hashCode() : 0);
    }

    public final List<UniversalLayoutData> i() {
        return this.children;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final L7.g getDirection() {
        return this.direction;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final L7.h getDisplay() {
        return this.display;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Float getFlex() {
        return this.flex;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final u getFlexBasis() {
        return this.flexBasis;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final L7.j getFlexDirection() {
        return this.flexDirection;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final Float getFlexGrow() {
        return this.flexGrow;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final Float getFlexShrink() {
        return this.flexShrink;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final v getFlexWrap() {
        return this.flexWrap;
    }

    public final Map<k, u> r() {
        return this.gap;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final Boolean getHeightAuto() {
        return this.heightAuto;
    }

    public String toString() {
        return "UniversalLayoutData(id=" + this.id + ", type=" + this.type + ", value=" + this.value + ", style=" + this.style + ", children=" + this.children + ", direction=" + this.direction + ", flexDirection=" + this.flexDirection + ", justifyContent=" + this.justifyContent + ", alignContent=" + this.alignContent + ", alignItems=" + this.alignItems + ", alignSelf=" + this.alignSelf + ", positionType=" + this.positionType + ", flexWrap=" + this.flexWrap + ", overflow=" + this.overflow + ", display=" + this.display + ", flex=" + this.flex + ", flexGrow=" + this.flexGrow + ", flexShrink=" + this.flexShrink + ", flexBasis=" + this.flexBasis + ", position=" + this.position + ", margin=" + this.margin + ", padding=" + this.padding + ", border=" + this.border + ", gap=" + this.gap + ", boxSizing=" + this.boxSizing + ", width=" + this.width + ", widthPercent=" + this.widthPercent + ", widthAuto=" + this.widthAuto + ", height=" + this.height + ", heightPercent=" + this.heightPercent + ", heightAuto=" + this.heightAuto + ", minWidth=" + this.minWidth + ", minHeight=" + this.minHeight + ", maxWidth=" + this.maxWidth + ", maxHeight=" + this.maxHeight + ", aspectRatio=" + this.aspectRatio + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final Float getHeightPercent() {
        return this.heightPercent;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final l getJustifyContent() {
        return this.justifyContent;
    }

    public final Map<L7.i, u> x() {
        return this.margin;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final u getMaxHeight() {
        return this.maxHeight;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final u getMaxWidth() {
        return this.maxWidth;
    }
}
