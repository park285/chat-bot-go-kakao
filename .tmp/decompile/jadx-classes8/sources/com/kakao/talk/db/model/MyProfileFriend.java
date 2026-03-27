package com.kakao.talk.db.model;

import Kp.b;
import Qr.w;
import Sz0.t;
import com.kakao.talk.application.App;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import qP.d;
import ry0.C0989d;
import ry0.C2543d;

/* JADX INFO: compiled from: MyProfileFriend.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0017¢\u0006\u0004\b\u0002\u0010\u0003BA\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0002\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0003J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0014\u0010\u0003¨\u0006\u0015"}, d2 = {"Lcom/kakao/talk/db/model/MyProfileFriend;", "Lcom/kakao/talk/db/model/Friend;", "<init>", "()V", "", "profileImageUrl", "fullProfileImageUrl", "originalProfileImageUrl", "statusMessage", "nickName", "vBoard", "", "screenToken", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "", "J2", "LqP/d;", "profile", "F2", "(LqP/d;)V", "I2", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MyProfileFriend extends Friend {
    @Deprecated
    public MyProfileFriend() {
        I2();
    }

    public final void F2(d profile) {
        Object objB;
        Intrinsics.j(profile, "profile");
        try {
            Result.Companion companion = Result.D;
            b bVar = b.a;
            F1(C0989d.a(bVar).getUserId());
            l2(new C2543d(null, false, 2, null).b());
            d2(profile.k());
            D1(profile.c());
            V1(profile.h());
            f2(profile.l());
            S1(t.U(profile.f()));
            C1(profile.f());
            j2(Lp.d.INSTANCE.a(Lp.d.NORMAL.getValue()));
            i2(w.INSTANCE.a(w.Me.getValue()));
            o1(C0989d.a(bVar).l());
            n2(profile.d().l());
            if (E0()) {
                S1(App.I.a().getString(2132026088));
            }
            objB = Result.b(Unit.a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        Result.e(objB);
    }

    @Deprecated
    public final void I2() {
        F2(com.kakao.talk.myprofile.data.a.a.j());
    }

    public final void J2() {
        Object objB;
        try {
            Result.Companion companion = Result.D;
            b bVar = b.a;
            F1(C0989d.a(bVar).getUserId());
            l2(new C2543d(null, false, 2, null).b());
            j2(Lp.d.INSTANCE.a(Lp.d.NORMAL.getValue()));
            i2(w.INSTANCE.a(w.Me.getValue()));
            o1(C0989d.a(bVar).l());
            if (E0()) {
                S1(App.I.a().getString(2132026088));
            }
            objB = Result.b(Unit.a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        Result.e(objB);
    }

    public MyProfileFriend(String str, String str2, String str3, String str4, String str5, String str6, long j) {
        Object objB;
        Intrinsics.j(str, "profileImageUrl");
        Intrinsics.j(str2, "fullProfileImageUrl");
        Intrinsics.j(str3, "originalProfileImageUrl");
        Intrinsics.j(str4, "statusMessage");
        Intrinsics.j(str5, "nickName");
        Intrinsics.j(str6, "vBoard");
        try {
            Result.Companion companion = Result.D;
            b bVar = b.a;
            F1(C0989d.a(bVar).getUserId());
            l2(new C2543d(null, false, 2, null).b());
            d2(str);
            D1(str2);
            V1(str3);
            f2(str4);
            S1(t.U(str5));
            C1(str5);
            j2(Lp.d.INSTANCE.a(Lp.d.NORMAL.getValue()));
            i2(w.INSTANCE.a(w.Me.getValue()));
            o1(C0989d.a(bVar).l());
            n2(str6);
            e2(j);
            if (E0()) {
                S1(App.I.a().getString(2132026088));
            }
            objB = Result.b(Unit.a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        Result.e(objB);
    }
}
