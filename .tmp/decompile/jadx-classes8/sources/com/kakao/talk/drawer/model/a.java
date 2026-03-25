package com.kakao.talk.drawer.model;

import L00.H;
import com.kakao.talk.util.n;
import java.io.File;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: CacheableTalkMediaAttributes.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\t\u0010\u0007J\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\r\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0007R\u0014\u0010\u0019\u001a\u00020\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0007R\u0014\u0010\u001d\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/kakao/talk/drawer/model/a;", "", "LOp/c;", "v", "()LOp/c;", "", "h", "()Ljava/lang/String;", "K", "G", "Ljava/io/File;", "J", "()Ljava/io/File;", "H", "", "u", "()J", "chatId", "A", "contentLogId", "q", "kageToken", "LAu/c;", "a", "()LAu/c;", "contentType", "getThumbnailUrl", "thumbnailUrl", "getSize", "size", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: com.kakao.talk.drawer.model.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CacheableTalkMediaAttributes.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C0328a {
        public static File a(a aVar) {
            String strK = aVar.K();
            if (strK == null || StringsKt__StringsKt.z0(strK)) {
                return null;
            }
            return n.t(strK, String.valueOf(aVar.u()), aVar.v().getValue());
        }

        public static String b(a aVar) {
            return H.g(aVar, false, 2, (Object) null);
        }

        public static File c(a aVar) {
            String strG = aVar.G();
            if (strG == null || StringsKt__StringsKt.z0(strG)) {
                return null;
            }
            return n.t(strG, String.valueOf(aVar.u()), aVar.v().getValue());
        }

        public static String d(a aVar) {
            return H.d(aVar, true);
        }
    }

    long A();

    String G();

    File H();

    File J();

    String K();

    Au.c a();

    long getSize();

    String getThumbnailUrl();

    String h();

    String q();

    long u();

    Op.c v();
}
