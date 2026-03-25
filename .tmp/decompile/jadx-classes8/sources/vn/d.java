package vn;

import com.kakao.talk.bubble.universal.data.dto.UniversalTextConfigDataDto;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import wn.UniversalTextConfigData;

/* JADX INFO: compiled from: UniversalStyleDataMapper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/kakao/talk/bubble/universal/data/dto/UniversalStyleDataDto;", "Lwn/g;", "c", "(Lcom/kakao/talk/bubble/universal/data/dto/UniversalStyleDataDto;)Lwn/g;", "", "value", "", "a", "(Ljava/lang/String;)Ljava/lang/Integer;", "Landroid/widget/ImageView$ScaleType;", "b", "(Ljava/lang/String;)Landroid/widget/ImageView$ScaleType;", "Lcom/kakao/talk/bubble/universal/data/dto/UniversalTextConfigDataDto;", "Lwn/i;", "d", "(Lcom/kakao/talk/bubble/universal/data/dto/UniversalTextConfigDataDto;)Lwn/i;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class d {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r2.equals("flex-end") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
    
        if (r2.equals("start") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0032, code lost:
    
        if (r2.equals("right") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003b, code lost:
    
        if (r2.equals("left") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0044, code lost:
    
        if (r2.equals("end") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004e, code lost:
    
        return 8388613;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0055, code lost:
    
        if (r2.equals("flex-start") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005f, code lost:
    
        return 8388611;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Integer a(java.lang.String r2) {
        /*
            r0 = 0
            if (r2 == 0) goto Lf
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r2 = r2.toLowerCase(r1)
            java.lang.String r1 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.i(r2, r1)
            goto L10
        Lf:
            r2 = r0
        L10:
            if (r2 == 0) goto L70
            int r1 = r2.hashCode()
            switch(r1) {
                case -1364013995: goto L60;
                case -46581362: goto L4f;
                case 100571: goto L3e;
                case 3317767: goto L35;
                case 108511772: goto L2c;
                case 109757538: goto L23;
                case 1742952711: goto L1a;
                default: goto L19;
            }
        L19:
            goto L70
        L1a:
            java.lang.String r1 = "flex-end"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L47
            goto L70
        L23:
            java.lang.String r1 = "start"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L58
            goto L70
        L2c:
            java.lang.String r1 = "right"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L47
            goto L70
        L35:
            java.lang.String r1 = "left"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L58
            goto L70
        L3e:
            java.lang.String r1 = "end"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L47
            goto L70
        L47:
            r2 = 8388613(0x800005, float:1.175495E-38)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        L4f:
            java.lang.String r1 = "flex-start"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L58
            goto L70
        L58:
            r2 = 8388611(0x800003, float:1.1754948E-38)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        L60:
            java.lang.String r1 = "center"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L69
            goto L70
        L69:
            r2 = 17
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        L70:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vn.d.a(java.lang.String):java.lang.Integer");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
    
        if (r8.equals("fitcenter") == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0038, code lost:
    
        if (r8.equals("centercrop") == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
    
        if (r8.equals("fill") == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005f, code lost:
    
        return android.widget.ImageView.ScaleType.CENTER_CROP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0066, code lost:
    
        if (r8.equals("fit") == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006b, code lost:
    
        return android.widget.ImageView.ScaleType.FIT_CENTER;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.widget.ImageView.ScaleType b(java.lang.String r8) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vn.d.b(java.lang.String):android.widget.ImageView$ScaleType");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final wn.UniversalStyleData c(com.kakao.talk.bubble.universal.data.dto.UniversalStyleDataDto r19) {
        /*
            Method dump skipped, instruction units count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vn.d.c(com.kakao.talk.bubble.universal.data.dto.UniversalStyleDataDto):wn.g");
    }

    public static final UniversalTextConfigData d(UniversalTextConfigDataDto universalTextConfigDataDto) {
        String lowerCase;
        String color = universalTextConfigDataDto.getColor();
        Integer numA = a(universalTextConfigDataDto.getAlign());
        List<String> listC = universalTextConfigDataDto.c();
        ArrayList arrayList = null;
        if (listC != null) {
            ArrayList arrayList2 = new ArrayList();
            for (String str : listC) {
                if (StringsKt__StringsKt.z0(str)) {
                    str = null;
                }
                if (str != null) {
                    lowerCase = str.toLowerCase(Locale.ROOT);
                    Intrinsics.i(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = null;
                }
                if (lowerCase != null) {
                    arrayList2.add(lowerCase);
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList = arrayList2;
            }
        }
        return new UniversalTextConfigData(color, numA, arrayList);
    }
}
