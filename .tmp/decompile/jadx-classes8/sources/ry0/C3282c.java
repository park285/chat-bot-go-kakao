package ry0;

import Kp.c;
import android.content.Context;
import i50.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C1064B;

/* JADX INFO: renamed from: uq.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MediaPermission.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u001a)\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\"\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\b\u0010\t\"\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Landroid/content/Context;", "context", "", "", "permissions", "", "b", "(Landroid/content/Context;[Ljava/lang/String;)Z", "c", "()Z", "isGrantedOnlyReadMediaVisualUserSelected", "a", "()[Ljava/lang/String;", "READ_EXTERNAL_MEDIA_PERMISSIONS", "core_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C3282c {
    public static final String[] a() {
        List listCreateListBuilder = i.createListBuilder();
        b bVar = b.a;
        if (bVar.e()) {
            listCreateListBuilder.add("android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
            listCreateListBuilder.add("android.permission.ACCESS_MEDIA_LOCATION");
            listCreateListBuilder.add("android.permission.READ_MEDIA_IMAGES");
            listCreateListBuilder.add("android.permission.READ_MEDIA_VIDEO");
        } else if (bVar.d()) {
            listCreateListBuilder.add("android.permission.READ_MEDIA_IMAGES");
            listCreateListBuilder.add("android.permission.READ_MEDIA_VIDEO");
            listCreateListBuilder.add("android.permission.ACCESS_MEDIA_LOCATION");
        } else {
            listCreateListBuilder.add("android.permission.WRITE_EXTERNAL_STORAGE");
            if (C1064B.a.V()) {
                listCreateListBuilder.add("android.permission.ACCESS_MEDIA_LOCATION");
            }
        }
        return (String[]) i.build(listCreateListBuilder).toArray(new String[0]);
    }

    public static final boolean b(Context context, String... strArr) {
        Intrinsics.j(context, "context");
        Intrinsics.j(strArr, "permissions");
        for (String str : strArr) {
            if (D2.b.checkSelfPermission(context, str) != 0) {
                return false;
            }
        }
        return true;
    }

    public static final boolean c() {
        if (!b.a.e()) {
            return false;
        }
        Kp.b bVar = Kp.b.a;
        return b(c.b(bVar), "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") && !b(c.b(bVar), "android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO");
    }
}
