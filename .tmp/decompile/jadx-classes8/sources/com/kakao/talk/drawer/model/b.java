package com.kakao.talk.drawer.model;

import Au.s;
import Mz0.l;
import Wu.L0;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DrawerItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0004R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/kakao/talk/drawer/model/b;", "LAu/s;", "", "a0", "()J", "", "getName", "()Ljava/lang/String;", "name", "getSize", "size", "D", "expiredTime", "j", "contentRelayToken", "f0", "fileUri", "LWu/L0;", "M", "()LWu/L0;", "drawerItemViewType", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface b extends s {

    /* JADX INFO: compiled from: DrawerItem.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static L0 a(b bVar) {
            String strD = l.d(bVar.getName());
            Intrinsics.i(strD, "getExtension(...)");
            String lowerCase = strD.toLowerCase(Locale.ROOT);
            Intrinsics.i(lowerCase, "toLowerCase(...)");
            ch.b bVar2 = ch.b.a;
            return ArraysKt___ArraysKt.l0(bVar2.d(), lowerCase) ? L0.PHOTO_VIEW : ArraysKt___ArraysKt.l0(bVar2.e(), lowerCase) ? L0.VIDEO_VIEW : L0.FILE_VIEW;
        }
    }

    long D();

    L0 M();

    long a0();

    String f0();

    String getName();

    long getSize();

    String j();
}
