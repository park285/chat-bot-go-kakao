package com.kakao.talk.bubble.leverage.view.content;

import Cy0.a;
import Dr.a;
import EK.k;
import IZ.V1;
import Ry0.C1118q;
import an.C1580b;
import android.app.Activity;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.B;
import androidx.lifecycle.C;
import androidx.lifecycle.o0;
import bU.E;
import com.kakao.talk.application.App;
import com.kakao.talk.bubble.leverage.model.LeverageAttachment;
import com.kakao.talk.bubble.leverage.model.LeverageInfo;
import com.kakao.talk.bubble.leverage.model.component.Button;
import com.kakao.talk.bubble.leverage.model.component.ButtonListItem;
import com.kakao.talk.bubble.leverage.model.component.ButtonType;
import com.kakao.talk.bubble.leverage.model.component.Link;
import com.kakao.talk.bubble.leverage.model.component.ServiceSetting;
import com.kakao.talk.bubble.leverage.model.component.Thumbnail;
import com.kakao.talk.bubble.leverage.model.content.calendar.CalendarContent;
import com.kakao.talk.bubble.leverage.model.content.calendar.CalendarUser;
import com.kakao.talk.bubble.leverage.view.content.n;
import com.kakao.talk.core.ui.widget.dialog.b;
import com.kakao.talk.db.model.Friend;
import com.kakao.talk.imagekiller.e;
import com.kakao.talk.imagekiller.h;
import com.kakao.talk.imagekiller.j;
import com.kakao.talk.model.kakaolink.b;
import com.kakao.talk.plusfriend.util.PlusFriendProfileResult;
import com.kakao.talk.util.IntentUtils;
import com.kakao.talk.util.KLinkify;
import com.kakao.talk.widget.CenterImageSpan;
import com.kakao.talk.widget.ProfileView;
import eA.C1938i;
import iq.EnumC2825b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import jp.C2844b;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.w;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import mf.O3;
import org.json.JSONException;
import org.json.JSONObject;
import ry0.C0710j;
import ry0.C0800d;
import ry0.C2730t;
import ry0.C3093Z;
import ry0.M;
import ry0.O;
import ry0.d0;

/* JADX INFO: compiled from: LeverageViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000þ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 v2\u00020\u0001:\u0002\u0094\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ!\u0010!\u001a\u00020\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u00112\u0006\u0010 \u001a\u00020\u0017H\u0002¢\u0006\u0004\b!\u0010\"J!\u0010$\u001a\u00020\u00172\b\u0010#\u001a\u0004\u0018\u00010\u00112\u0006\u0010 \u001a\u00020\u0017H\u0002¢\u0006\u0004\b$\u0010\"J'\u0010+\u001a\u00020*2\u0006\u0010%\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b+\u0010,J'\u00100\u001a\u00020\b2\u0006\u0010.\u001a\u00020-2\u0006\u0010)\u001a\u00020(2\u0006\u0010/\u001a\u00020\u0017H\u0002¢\u0006\u0004\b0\u00101J\u001f\u00103\u001a\u00020\b2\u0006\u0010.\u001a\u0002022\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b3\u00104J#\u00107\u001a\b\u0012\u0004\u0012\u00020(052\f\u00106\u001a\b\u0012\u0004\u0012\u00020(05H\u0002¢\u0006\u0004\b7\u00108J#\u00109\u001a\b\u0012\u0004\u0012\u00020(052\f\u00106\u001a\b\u0012\u0004\u0012\u00020(05H\u0002¢\u0006\u0004\b9\u00108J!\u0010=\u001a\u00020\b2\b\u0010:\u001a\u0004\u0018\u00010*2\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020\b2\u0006\u0010:\u001a\u00020*H\u0002¢\u0006\u0004\b?\u0010@J \u0010A\u001a\u00020\b2\u0006\u0010:\u001a\u00020*2\u0006\u0010<\u001a\u00020;H\u0082@¢\u0006\u0004\bA\u0010BJ\u001a\u0010D\u001a\u0004\u0018\u00010C2\u0006\u0010\u0003\u001a\u00020\u0002H\u0082@¢\u0006\u0004\bD\u0010EJ*\u0010I\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010G\u001a\u00020F2\b\u0010'\u001a\u0004\u0018\u00010HH\u0082@¢\u0006\u0004\bI\u0010JJ\u001f\u0010L\u001a\u00020\b2\u0006\u0010K\u001a\u00020F2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\bL\u0010MJ\u001f\u0010N\u001a\u00020\b2\u0006\u0010K\u001a\u00020F2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\bN\u0010MJ\u0012\u0010O\u001a\u0004\u0018\u00010CH\u0082@¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\bH\u0002¢\u0006\u0004\bQ\u0010\nJ!\u0010S\u001a\u00020\b2\u0006\u0010.\u001a\u00020\u000b2\b\b\u0002\u0010R\u001a\u00020\u0017H\u0002¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u0017H\u0002¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\u0017H\u0016¢\u0006\u0004\bW\u0010VJ\u0011\u0010X\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\u0017H\u0016¢\u0006\u0004\bZ\u0010VJ\r\u0010[\u001a\u00020\u0017¢\u0006\u0004\b[\u0010VJ\r\u0010\\\u001a\u00020\u0017¢\u0006\u0004\b\\\u0010VJ\r\u0010]\u001a\u00020\u0017¢\u0006\u0004\b]\u0010VJ\r\u0010^\u001a\u00020\u0017¢\u0006\u0004\b^\u0010VJ\r\u0010_\u001a\u00020\u0017¢\u0006\u0004\b_\u0010VJ\r\u0010`\u001a\u00020\u0017¢\u0006\u0004\b`\u0010VJ\r\u0010a\u001a\u00020\u0017¢\u0006\u0004\ba\u0010VJ\r\u0010b\u001a\u00020\u0017¢\u0006\u0004\bb\u0010VJ\r\u0010c\u001a\u00020\u0017¢\u0006\u0004\bc\u0010VJ\r\u0010d\u001a\u00020\u0017¢\u0006\u0004\bd\u0010VJ\r\u0010e\u001a\u00020\u0017¢\u0006\u0004\be\u0010VJ\r\u0010f\u001a\u00020\u0017¢\u0006\u0004\bf\u0010VJ/\u0010n\u001a\u00020\b2\u0006\u0010h\u001a\u00020g2\b\u0010j\u001a\u0004\u0018\u00010i2\u0006\u0010k\u001a\u00020\u00172\u0006\u0010m\u001a\u00020l¢\u0006\u0004\bn\u0010oJ\u0017\u0010p\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\bp\u0010\u000eJ\u0017\u0010q\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\bq\u0010\u000eJ\u0017\u0010r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\br\u0010\u000eJ\u001f\u0010t\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010s\u001a\u00020\u0017¢\u0006\u0004\bt\u0010TJ\u001f\u0010u\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010s\u001a\u00020\u0017¢\u0006\u0004\bu\u0010TJ\u0017\u0010v\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\bv\u0010\u000eJ\u0017\u0010w\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\bw\u0010\u000eJ%\u0010}\u001a\u00020\b2\u0006\u0010:\u001a\u00020x2\u0006\u0010z\u001a\u00020y2\u0006\u0010|\u001a\u00020{¢\u0006\u0004\b}\u0010~J.\u0010\u0080\u0001\u001a\u00020\b2\b\u0010:\u001a\u0004\u0018\u00010*2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u007f\u001a\u00020\u0017¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J0\u0010\u0082\u0001\u001a\u00020\b2\b\u0010:\u001a\u0004\u0018\u00010*2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u007f\u001a\u00020\u0017H\u0007¢\u0006\u0006\b\u0082\u0001\u0010\u0081\u0001J\u001a\u0010\u0085\u0001\u001a\u00020\b2\b\u0010\u0084\u0001\u001a\u00030\u0083\u0001¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J(\u0010\u0089\u0001\u001a\u00020\b2\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u00112\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J2\u0010\u008b\u0001\u001a\u00020\u00172\u0006\u0010.\u001a\u00020\u000b2\u000e\u00106\u001a\n\u0012\u0004\u0012\u00020(\u0018\u0001052\u0006\u0010'\u001a\u00020&H\u0004¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J2\u0010\u008d\u0001\u001a\u00020\u00172\u0006\u0010.\u001a\u00020\u000b2\u000e\u00106\u001a\n\u0012\u0004\u0012\u00020(\u0018\u0001052\u0006\u0010'\u001a\u00020&H\u0004¢\u0006\u0006\b\u008d\u0001\u0010\u008c\u0001J\u001d\u0010\u008f\u0001\u001a\u00020\b2\t\u0010:\u001a\u0005\u0018\u00010\u008e\u0001H\u0016¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J%\u0010\u0092\u0001\u001a\u00020\b2\u0006\u0010:\u001a\u00020*2\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001R(\u0010\u0003\u001a\u00020\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R)\u0010 \u0001\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R*\u0010§\u0001\u001a\u00030¡\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0006\b\u009b\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R,\u0010¯\u0001\u001a\u0005\u0018\u00010¨\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001R)\u0010h\u001a\u00020g2\u0007\u0010°\u0001\u001a\u00020g8\u0006@BX\u0086.¢\u0006\u0010\n\u0006\b±\u0001\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001R-\u0010j\u001a\u0004\u0018\u00010i2\t\u0010°\u0001\u001a\u0004\u0018\u00010i8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\bµ\u0001\u0010¶\u0001\u001a\u0006\b·\u0001\u0010¸\u0001R(\u0010k\u001a\u00020\u00172\u0007\u0010°\u0001\u001a\u00020\u00178\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\b¹\u0001\u0010º\u0001\u001a\u0005\bº\u0001\u0010VR)\u0010m\u001a\u00020l2\u0007\u0010°\u0001\u001a\u00020l8\u0006@BX\u0086.¢\u0006\u0010\n\u0006\b»\u0001\u0010¼\u0001\u001a\u0006\b½\u0001\u0010¾\u0001R\u0018\u0010Â\u0001\u001a\u00030¿\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R&\u0010s\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÃ\u0001\u0010º\u0001\u001a\u0004\bs\u0010V\"\u0006\bÄ\u0001\u0010Å\u0001R)\u0010Ì\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÆ\u0001\u0010Ç\u0001\u001a\u0006\bÈ\u0001\u0010É\u0001\"\u0006\bÊ\u0001\u0010Ë\u0001R,\u0010Ô\u0001\u001a\u0005\u0018\u00010Í\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÎ\u0001\u0010Ï\u0001\u001a\u0006\bÐ\u0001\u0010Ñ\u0001\"\u0006\bÒ\u0001\u0010Ó\u0001R)\u0010Û\u0001\u001a\u00020\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bÕ\u0001\u0010Ö\u0001\u001a\u0006\b×\u0001\u0010Ø\u0001\"\u0006\bÙ\u0001\u0010Ú\u0001R*\u0010ã\u0001\u001a\u00030Ü\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÝ\u0001\u0010Þ\u0001\u001a\u0006\bß\u0001\u0010à\u0001\"\u0006\bá\u0001\u0010â\u0001R \u0010è\u0001\u001a\u00030ä\u00018DX\u0084\u0084\u0002¢\u0006\u000f\n\u0005\bN\u0010å\u0001\u001a\u0006\bæ\u0001\u0010ç\u0001R\u0018\u0010ë\u0001\u001a\u00030é\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010ê\u0001¨\u0006ì\u0001"}, d2 = {"Lcom/kakao/talk/bubble/leverage/view/content/n;", "", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/leverage/model/LeverageInfo;", "info", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/leverage/model/LeverageInfo;)V", "", "F0", "()V", "Landroid/view/ViewGroup;", "layout", "U0", "(Landroid/view/ViewGroup;)V", "Lcom/kakao/talk/bubble/leverage/model/component/Link;", "link", "", "clickPos", "o0", "(Lcom/kakao/talk/bubble/leverage/model/component/Link;Ljava/lang/String;)V", "n0", "url", "", "Y", "(Ljava/lang/String;)Z", "Landroid/net/Uri;", "uri", "a0", "(Landroid/net/Uri;)Z", "b0", "execUrl", "isExternalUrl", "m0", "(Ljava/lang/String;Z)Z", "jumpUrl", "f0", "viewGroup", "", "buttonType", "Lcom/kakao/talk/bubble/leverage/model/component/ButtonListItem;", "buttonListItem", "Landroid/view/View;", "y", "(Landroid/view/ViewGroup;ILcom/kakao/talk/bubble/leverage/model/component/ButtonListItem;)Landroid/view/View;", "Landroid/widget/LinearLayout;", "buttonContainer", "isHighlightButton", "x0", "(Landroid/widget/LinearLayout;Lcom/kakao/talk/bubble/leverage/model/component/ButtonListItem;Z)V", "Landroid/widget/RelativeLayout;", "J0", "(Landroid/widget/RelativeLayout;Lcom/kakao/talk/bubble/leverage/model/component/ButtonListItem;)V", "", "buttonListItems", "E", "(Ljava/util/List;)Ljava/util/List;", "M", "view", "Lcom/kakao/talk/bubble/leverage/model/component/Button;", "button", "s0", "(Landroid/view/View;Lcom/kakao/talk/bubble/leverage/model/component/Button;)V", "q0", "(Landroid/view/View;)V", "O0", "(Landroid/view/View;Lcom/kakao/talk/bubble/leverage/model/component/Button;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakao/talk/db/model/Friend;", "h0", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "channelId", "Lcom/kakao/talk/bubble/leverage/model/component/ButtonType;", "u", "(Landroid/content/Context;JLcom/kakao/talk/bubble/leverage/model/component/ButtonType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "profileId", "M0", "(JLandroid/content/Context;)V", "o", "g0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "P0", "isVisible", "v0", "(Landroid/view/ViewGroup;Z)V", "k0", "()Z", "T", "z", "()Lcom/kakao/talk/bubble/leverage/model/component/Link;", "V", "X", "e0", "d0", "W", "P", "Q", "c0", "R", "S", "t", "U", "L0", "Lhp/t;", "chatRoom", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "isMineChatLog", "LOp/c;", "chatMessageType", "y0", "(Lhp/t;Lcom/kakao/talk/db/model/chatlog/c;ZLOp/c;)V", "r", "s", "V0", "isBrightBackground", "Q0", "R0", "q", "T0", "Landroid/widget/ImageView;", "Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;", "thumbnail", "Landroid/widget/ImageView$ScaleType;", "scaleType", "i0", "(Landroid/widget/ImageView;Lcom/kakao/talk/bubble/leverage/model/component/Thumbnail;Landroid/widget/ImageView$ScaleType;)V", "useDefaultLink", "l0", "(Landroid/view/View;Lcom/kakao/talk/bubble/leverage/model/component/Link;Z)V", "z0", "Ljava/lang/Runnable;", "success", "r0", "(Ljava/lang/Runnable;)V", "clickUrl", "clickPosition", "p0", "(Ljava/lang/String;Ljava/lang/String;)V", "S0", "(Landroid/view/ViewGroup;Ljava/util/List;I)Z", "p", "Landroid/widget/TextView;", "x", "(Landroid/widget/TextView;)V", "name", "E0", "(Landroid/view/View;Ljava/lang/String;)V", "a", "Landroid/content/Context;", "D", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "b", "I", "F", "()I", "G0", "(I)V", "footerType", "Landroid/view/LayoutInflater;", "c", "Landroid/view/LayoutInflater;", "()Landroid/view/LayoutInflater;", "setInflater", "(Landroid/view/LayoutInflater;)V", "inflater", "Landroid/view/View$OnLongClickListener;", "d", "Landroid/view/View$OnLongClickListener;", "K", "()Landroid/view/View$OnLongClickListener;", "H0", "(Landroid/view/View$OnLongClickListener;)V", "onLongClickListener", "value", "e", "Lhp/t;", "C", "()Lhp/t;", "f", "Lcom/kakao/talk/db/model/chatlog/c;", "A", "()Lcom/kakao/talk/db/model/chatlog/c;", "g", "Z", "h", "LOp/c;", "B", "()LOp/c;", "Landroid/graphics/Bitmap$Config;", "i", "Landroid/graphics/Bitmap$Config;", "bitmapConfig", "j", "u0", "(Z)V", "k", "Ljava/lang/String;", "N", "()Ljava/lang/String;", "K0", "(Ljava/lang/String;)V", "searchKeyword", "LBf/n;", "l", "LBf/n;", "L", "()LBf/n;", "I0", "(LBf/n;)V", "recyclerItem", "m", "Lcom/kakao/talk/bubble/leverage/model/LeverageInfo;", "J", "()Lcom/kakao/talk/bubble/leverage/model/LeverageInfo;", "setLeverageInfo", "(Lcom/kakao/talk/bubble/leverage/model/LeverageInfo;)V", "leverageInfo", "Lcom/kakao/talk/imagekiller/h;", "n", "Lcom/kakao/talk/imagekiller/h;", "H", "()Lcom/kakao/talk/imagekiller/h;", "setImageHttpWorker", "(Lcom/kakao/talk/imagekiller/h;)V", "imageHttpWorker", "LyK/e;", "Lkotlin/Lazy;", "G", "()LyK/e;", "iconImageLoader", "LCy0/a;", "LCy0/a;", "addChannelMutex", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public abstract class n {
    public static final int r = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int footerType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public LayoutInflater inflater;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public View.OnLongClickListener onLongClickListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public C2730t chatRoom;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public com.kakao.talk.db.model.chatlog.c chatLog;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean isMineChatLog;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Op.c chatMessageType;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Bitmap.Config bitmapConfig;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean isBrightBackground;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public String searchKeyword;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Bf.n recyclerItem;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public LeverageInfo leverageInfo;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public com.kakao.talk.imagekiller.h imageHttpWorker;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy iconImageLoader;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Cy0.a addChannelMutex;

    /* JADX INFO: compiled from: LeverageViewItem.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[b.h.values().length];
            try {
                iArr[b.h.BOTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.h.SENDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.h.RECEIVER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
            int[] iArr2 = new int[ButtonType.values().length];
            try {
                iArr2[ButtonType.ADDCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ButtonType.ADDCH2.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ButtonType.RICH.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            b = iArr2;
            int[] iArr3 = new int[Rm.a.values().length];
            try {
                iArr3[Rm.a.COMMERCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[Rm.a.FEED.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[Rm.a.LIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[Rm.a.MUSIC.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[Rm.a.PROFILE.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            c = iArr3;
        }
    }

    /* JADX INFO: compiled from: LeverageViewItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.bubble.leverage.view.content.LeverageViewItem$addChannelDirectly$1", f = "LeverageViewItem.kt", l = {1046}, m = "invokeSuspend")
    public static final class c extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ Context D;
        public final /* synthetic */ long E;
        public final /* synthetic */ Map<String, String> F;
        public final /* synthetic */ n G;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, long j, Map<String, String> map, n nVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.D = context;
            this.E = j;
            this.F = map;
            this.G = nVar;
        }

        public static final void b(n nVar) {
            nVar.P0();
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.D, this.E, this.F, this.G, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            c cVar;
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                E e = E.a;
                Context context = this.D;
                final n nVar = this.G;
                Runnable runnable = new Runnable() { // from class: Ym.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        n.c.b(nVar);
                    }
                };
                long j = this.E;
                Map<String, String> map = this.F;
                this.C = 1;
                cVar = this;
                obj = e.t(context, runnable, j, map, cVar);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                cVar = this;
            }
            Result result = (Result) obj;
            if (result != null) {
                Object objJ = result.j();
                n nVar2 = cVar.G;
                Context context2 = cVar.D;
                if (Result.h(objJ)) {
                    ((Boolean) objJ).getClass();
                    nVar2.P0();
                    C3093Z.g(2132018672, 0, context2, 0L, 10, null);
                }
                n nVar3 = cVar.G;
                Context context3 = cVar.D;
                if (Result.e(objJ) != null) {
                    nVar3.P0();
                    C3093Z.g(2132019104, 0, context3, 0L, 10, null);
                }
                Result.a(objJ);
            }
            return Unit.a;
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: LeverageViewItem.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.bubble.leverage.view.content.LeverageViewItem", f = "LeverageViewItem.kt", l = {993}, m = "checkChannelProfile")
    public static final class d extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return n.this.u(null, 0L, null, this);
        }
    }

    /* JADX INFO: compiled from: LeverageViewItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "Lcom/kakao/talk/db/model/Friend;", "<anonymous>", "(Lry0/M;)Lcom/kakao/talk/db/model/Friend;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.bubble.leverage.view.content.LeverageViewItem$loadChannelFriend$2", f = "LeverageViewItem.kt", l = {}, m = "invokeSuspend")
    public static final class e extends SuspendLambda implements Function2<M, Continuation<? super Friend>, Object> {
        public int C;

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return n.this.new e(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            return n.this.C().i0();
        }

        public final Object invoke(M m, Continuation<? super Friend> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: LeverageViewItem.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.bubble.leverage.view.content.LeverageViewItem", f = "LeverageViewItem.kt", l = {962}, m = "loadChannelToAdd")
    public static final class f extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return n.this.h0(null, this);
        }
    }

    /* JADX INFO: compiled from: LeverageViewItem.kt */
    @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR$\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u001a\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001b\u0010\u0014¨\u0006\u001d"}, d2 = {"com/kakao/talk/bubble/leverage/view/content/n$g", "Lcom/kakao/talk/model/kakaolink/b$c;", "Lorg/json/JSONObject;", "b", "()Lorg/json/JSONObject;", "Lcom/kakao/talk/model/kakaolink/b$i;", "a", "Lcom/kakao/talk/model/kakaolink/b$i;", "getType", "()Lcom/kakao/talk/model/kakaolink/b$i;", "type", "", "Lcom/kakao/talk/model/kakaolink/b$d;", "[Lcom/kakao/talk/model/kakaolink/b$d;", "c", "()[Lcom/kakao/talk/model/kakaolink/b$d;", "actionInfos", "", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "url", "", "d", "Z", "()Z", "isAuth", "e", "dlgMsg", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g implements b.c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final b.i type;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final b.d[] actionInfos;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final String url;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final boolean isAuth;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final String dlgMsg;

        public g(Link link) {
            this.type = b.i.Companion.a(link.getLat());
            String lca = link.getLca();
            this.url = (lca == null || StringsKt__StringsKt.z0(lca)) ? link.getLmo() : link.getLca();
            this.isAuth = link.h();
            this.dlgMsg = link.getLad();
        }

        public JSONObject b() throws JSONException {
            return null;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public b.d[] getActionInfos() {
            return this.actionInfos;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public boolean getIsAuth() {
            return this.isAuth;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public String getDlgMsg() {
            return this.dlgMsg;
        }

        public b.i getType() {
            return this.type;
        }

        public String getUrl() {
            return this.url;
        }
    }

    /* JADX INFO: compiled from: LeverageViewItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.bubble.leverage.view.content.LeverageViewItem$setAddChClickListener$1$1", f = "LeverageViewItem.kt", l = {926}, m = "invokeSuspend")
    public static final class h extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ View E;
        public final /* synthetic */ Button F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(View view, Button button, Continuation<? super h> continuation) {
            super(2, continuation);
            this.E = view;
            this.F = button;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return n.this.new h(this.E, this.F, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                n nVar = n.this;
                View view = this.E;
                Button button = this.F;
                this.C = 1;
                if (nVar.O0(view, button, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: LeverageViewItem.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/kakao/talk/bubble/leverage/view/content/n$i", "LbU/E$b;", "", "b", "()V", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class i implements E.b {
        public final /* synthetic */ Context b;

        public i(Context context) {
            this.b = context;
        }

        public void a() {
            if (n.this.addChannelMutex.h()) {
                a.a.c(n.this.addChannelMutex, (Object) null, 1, (Object) null);
            }
            C3093Z.g(2132019104, 0, this.b, 0L, 10, null);
        }

        public void b() {
            if (n.this.addChannelMutex.h()) {
                a.a.c(n.this.addChannelMutex, (Object) null, 1, (Object) null);
            }
            C3093Z.g(2132023850, 0, this.b, 0L, 10, null);
        }
    }

    /* JADX INFO: compiled from: LeverageViewItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.bubble.leverage.view.content.LeverageViewItem$tryStartAddChannelProcess$2", f = "LeverageViewItem.kt", l = {949, 955}, m = "invokeSuspend")
    public static final class j extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public Object C;
        public Object D;
        public int E;
        public /* synthetic */ Object F;
        public final /* synthetic */ View H;
        public final /* synthetic */ Button I;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(View view, Button button, Continuation<? super j> continuation) {
            super(2, continuation);
            this.H = view;
            this.I = button;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            j jVar = n.this.new j(this.H, this.I, continuation);
            jVar.F = obj;
            return jVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:31:0x0091, code lost:
        
            if (r6.u(r7, r8, r10, r11) == r0) goto L32;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r13.E
                java.lang.String r2 = "getContext(...)"
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L34
                if (r1 == r4) goto L24
                if (r1 != r3) goto L1c
                kotlin.ResultKt.b(r14)     // Catch: java.lang.Throwable -> L17
                r11 = r13
                goto L94
            L17:
                r0 = move-exception
                r14 = r0
                r11 = r13
                goto La1
            L1c:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L24:
                java.lang.Object r1 = r13.D
                com.kakao.talk.bubble.leverage.model.component.Button r1 = (com.kakao.talk.bubble.leverage.model.component.Button) r1
                java.lang.Object r4 = r13.C
                android.view.View r4 = (android.view.View) r4
                java.lang.Object r6 = r13.F
                com.kakao.talk.bubble.leverage.view.content.n r6 = (com.kakao.talk.bubble.leverage.view.content.n) r6
                kotlin.ResultKt.b(r14)     // Catch: java.lang.Throwable -> L17
                goto L6b
            L34:
                kotlin.ResultKt.b(r14)
                java.lang.Object r14 = r13.F
                ry0.M r14 = (ry0.M) r14
                com.kakao.talk.bubble.leverage.view.content.n r14 = com.kakao.talk.bubble.leverage.view.content.n.this
                Cy0.a r14 = com.kakao.talk.bubble.leverage.view.content.n.k(r14)
                boolean r14 = Cy0.a.a.b(r14, r5, r4, r5)
                if (r14 != 0) goto L4a
                kotlin.Unit r13 = kotlin.Unit.a
                return r13
            L4a:
                com.kakao.talk.bubble.leverage.view.content.n r6 = com.kakao.talk.bubble.leverage.view.content.n.this
                android.view.View r14 = r13.H
                com.kakao.talk.bubble.leverage.model.component.Button r1 = r13.I
                kotlin.Result$Companion r7 = kotlin.Result.D     // Catch: java.lang.Throwable -> L9e
                android.content.Context r7 = r14.getContext()     // Catch: java.lang.Throwable -> L9e
                kotlin.jvm.internal.Intrinsics.i(r7, r2)     // Catch: java.lang.Throwable -> L9e
                r13.F = r6     // Catch: java.lang.Throwable -> L9e
                r13.C = r14     // Catch: java.lang.Throwable -> L9e
                r13.D = r1     // Catch: java.lang.Throwable -> L9e
                r13.E = r4     // Catch: java.lang.Throwable -> L9e
                java.lang.Object r4 = com.kakao.talk.bubble.leverage.view.content.n.l(r6, r7, r13)     // Catch: java.lang.Throwable -> L9e
                if (r4 != r0) goto L68
                goto L93
            L68:
                r12 = r4
                r4 = r14
                r14 = r12
            L6b:
                com.kakao.talk.db.model.Friend r14 = (com.kakao.talk.db.model.Friend) r14     // Catch: java.lang.Throwable -> L9e
                if (r14 != 0) goto L75
                com.kakao.talk.bubble.leverage.view.content.n.n(r6)     // Catch: java.lang.Throwable -> L17
                kotlin.Unit r13 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L17
                return r13
            L75:
                android.content.Context r7 = r4.getContext()     // Catch: java.lang.Throwable -> L9e
                kotlin.jvm.internal.Intrinsics.i(r7, r2)     // Catch: java.lang.Throwable -> L9e
                long r8 = r14.getId()     // Catch: java.lang.Throwable -> L9e
                com.kakao.talk.bubble.leverage.model.component.ButtonType r10 = r1.getType()     // Catch: java.lang.Throwable -> L9e
                r13.F = r5     // Catch: java.lang.Throwable -> L9e
                r13.C = r5     // Catch: java.lang.Throwable -> L9e
                r13.D = r5     // Catch: java.lang.Throwable -> L9e
                r13.E = r3     // Catch: java.lang.Throwable -> L9e
                r11 = r13
                java.lang.Object r13 = com.kakao.talk.bubble.leverage.view.content.n.j(r6, r7, r8, r10, r11)     // Catch: java.lang.Throwable -> L9b
                if (r13 != r0) goto L94
            L93:
                return r0
            L94:
                kotlin.Unit r13 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L9b
                java.lang.Object r13 = kotlin.Result.b(r13)     // Catch: java.lang.Throwable -> L9b
                goto Lab
            L9b:
                r0 = move-exception
            L9c:
                r14 = r0
                goto La1
            L9e:
                r0 = move-exception
                r11 = r13
                goto L9c
            La1:
                kotlin.Result$Companion r13 = kotlin.Result.D
                java.lang.Object r13 = kotlin.ResultKt.a(r14)
                java.lang.Object r13 = kotlin.Result.b(r13)
            Lab:
                com.kakao.talk.bubble.leverage.view.content.n r14 = com.kakao.talk.bubble.leverage.view.content.n.this
                java.lang.Throwable r13 = kotlin.Result.e(r13)
                if (r13 == 0) goto Lb6
                com.kakao.talk.bubble.leverage.view.content.n.n(r14)
            Lb6:
                kotlin.Unit r13 = kotlin.Unit.a
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.bubble.leverage.view.content.n.j.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public n(Context context, LeverageInfo leverageInfo) {
        Intrinsics.j(context, "context");
        this.context = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.i(layoutInflaterFrom, "from(...)");
        this.inflater = layoutInflaterFrom;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        this.bitmapConfig = config;
        this.searchKeyword = "";
        this.leverageInfo = leverageInfo == null ? C1118q.o() : leverageInfo;
        this.imageHttpWorker = new com.kakao.talk.imagekiller.h(App.I.a());
        this.iconImageLoader = LazyKt__LazyJVMKt.b(new Function0() { // from class: Ym.g
            public final Object invoke() {
                return com.kakao.talk.bubble.leverage.view.content.n.O();
            }
        });
        this.addChannelMutex = Cy0.g.b(false, 1, (Object) null);
        com.kakao.talk.imagekiller.h hVar = this.imageHttpWorker;
        hVar.v(com.kakao.talk.imagekiller.e.i(e.b.Thumbnail));
        hVar.F(config);
        hVar.w(false);
    }

    public static /* synthetic */ void A0(n nVar, View view, Link link, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setClickListener");
        }
        if ((i2 & 4) != 0) {
            z = true;
        }
        nVar.z0(view, link, z);
    }

    public static final void B0(final n nVar, final View view, final Link link, final boolean z, View view2) {
        if (s50.b.a(500L)) {
            if (nVar.L0() && O3.q(nVar.C())) {
                b.Companion.d(com.kakao.talk.core.ui.widget.dialog.b.INSTANCE, nVar.context, null, 2, null).e0(2132020864).E(2132019114).S(2132025738, new Function2() { // from class: Ym.j
                    public final Object invoke(Object obj, Object obj2) {
                        return com.kakao.talk.bubble.leverage.view.content.n.C0(this.C, view, link, z, (Dialog) obj, obj2);
                    }
                }).G(2132017156, new Function2() { // from class: Ym.k
                    public final Object invoke(Object obj, Object obj2) {
                        return com.kakao.talk.bubble.leverage.view.content.n.D0((Dialog) obj, obj2);
                    }
                }).o(true).e().X3();
            } else {
                nVar.l0(view, link, z);
            }
        }
    }

    public static final Unit C0(n nVar, View view, Link link, boolean z, Dialog dialog, Object obj) {
        Intrinsics.j(dialog, "<unused var>");
        nVar.l0(view, link, z);
        return Unit.a;
    }

    public static final Unit D0(Dialog dialog, Object obj) {
        Intrinsics.j(dialog, "<unused var>");
        return Unit.a;
    }

    public static final void N0(n nVar) {
        if (nVar.addChannelMutex.h()) {
            a.a.c(nVar.addChannelMutex, (Object) null, 1, (Object) null);
        }
    }

    public static final yK.e O() {
        return yK.c.a.f().f().l(2131234134);
    }

    public static final void j0(n nVar, ImageView.ScaleType scaleType, ImageView imageView, boolean z, h.a aVar) {
        if (z) {
            imageView.setScaleType(scaleType);
        } else {
            imageView.setImageDrawable(new ColorDrawable(D2.b.getColor(nVar.context, 2131099885)));
        }
    }

    public static final void t0(n nVar, View view, Button button, View view2) {
        androidx.lifecycle.v vVarA;
        nVar.q0(view);
        Intrinsics.g(view2);
        B bA = o0.a(view2);
        if (bA == null || (vVarA = C.a(bA)) == null) {
            return;
        }
        ry0.i.d(vVarA, (CoroutineContext) null, (O) null, nVar.new h(view, button, null), 3, (Object) null);
    }

    public static final Unit v(ButtonType buttonType, n nVar, long j2, Context context, PlusFriendProfileResult plusFriendProfileResult) {
        Intrinsics.j(plusFriendProfileResult, "<unused var>");
        if (buttonType == ButtonType.ADDCH2) {
            nVar.o(j2, context);
        } else {
            nVar.M0(j2, context);
        }
        return Unit.a;
    }

    public static final Unit w(n nVar) {
        nVar.P0();
        return Unit.a;
    }

    public static /* synthetic */ void w0(n nVar, ViewGroup viewGroup, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setButtonContainerVisibility");
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        nVar.v0(viewGroup, z);
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final com.kakao.talk.db.model.chatlog.c getChatLog() {
        return this.chatLog;
    }

    public final Op.c B() {
        Op.c cVar = this.chatMessageType;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.B("chatMessageType");
        return null;
    }

    public final C2730t C() {
        C2730t c2730t = this.chatRoom;
        if (c2730t != null) {
            return c2730t;
        }
        Intrinsics.B("chatRoom");
        return null;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.kakao.talk.bubble.leverage.model.component.ButtonListItem> E(java.util.List<com.kakao.talk.bubble.leverage.model.component.ButtonListItem> r8) {
        /*
            r7 = this;
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r8 = r8.iterator()
        Lb:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L86
            java.lang.Object r1 = r8.next()
            r2 = r1
            com.kakao.talk.bubble.leverage.model.component.ButtonListItem r2 = (com.kakao.talk.bubble.leverage.model.component.ButtonListItem) r2
            com.kakao.talk.bubble.leverage.model.component.Button r3 = r2.getButton()
            r4 = 0
            if (r3 != 0) goto L21
            goto L80
        L21:
            boolean r5 = r7.isMineChatLog
            if (r5 == 0) goto L2a
            boolean r5 = r3.i()
            goto L2e
        L2a:
            boolean r5 = r3.h()
        L2e:
            if (r5 != 0) goto L31
            goto L80
        L31:
            com.kakao.talk.bubble.leverage.model.component.ButtonType r3 = r3.getType()
            if (r3 != 0) goto L39
            r3 = -1
            goto L41
        L39:
            int[] r5 = com.kakao.talk.bubble.leverage.view.content.n.b.b
            int r3 = r3.ordinal()
            r3 = r5[r3]
        L41:
            r5 = 1
            if (r3 == r5) goto L78
            r6 = 2
            if (r3 == r6) goto L65
            r6 = 3
            if (r3 == r6) goto L63
            com.kakao.talk.bubble.leverage.model.LeverageInfo r3 = r7.leverageInfo
            com.kakao.talk.bubble.leverage.model.component.Link r3 = r3.getLink()
            if (r3 == 0) goto L5a
            boolean r3 = r3.isValid()
            if (r3 != r5) goto L5a
            r3 = r5
            goto L5b
        L5a:
            r3 = r4
        L5b:
            if (r3 != 0) goto L63
            boolean r2 = r2.c()
            if (r2 == 0) goto L80
        L63:
            r4 = r5
            goto L80
        L65:
            hp.t r2 = r7.C()
            boolean r2 = mf.O3.C(r2)
            if (r2 == 0) goto L80
            com.kakao.talk.bubble.leverage.model.LeverageInfo r2 = r7.leverageInfo
            boolean r2 = r2.U()
            if (r2 == 0) goto L80
            goto L63
        L78:
            hp.t r2 = r7.C()
            boolean r4 = mf.O3.C(r2)
        L80:
            if (r4 == 0) goto Lb
            r0.add(r1)
            goto Lb
        L86:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.bubble.leverage.view.content.n.E(java.util.List):java.util.List");
    }

    public void E0(View view, String name) {
        Intrinsics.j(view, "view");
        view.setTag(2131365006, name);
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final int getFooterType() {
        return this.footerType;
    }

    public final void F0() {
        String serviceIcon;
        if (this.leverageInfo.O() || U()) {
            return;
        }
        if (P()) {
            this.footerType = 1;
            return;
        }
        if (Q()) {
            this.footerType = 3;
            return;
        }
        String serviceName = this.leverageInfo.getServiceName();
        if (serviceName == null || StringsKt__StringsKt.z0(serviceName) || (serviceIcon = this.leverageInfo.getServiceIcon()) == null || StringsKt__StringsKt.z0(serviceIcon)) {
            return;
        }
        if (V() && k0()) {
            return;
        }
        if (C2844b.s(C().y1())) {
            ServiceSetting serviceSetting = this.leverageInfo.getServiceSetting();
            if ((serviceSetting != null ? serviceSetting.getLink() : null) == null) {
                return;
            }
        }
        this.footerType = 2;
    }

    public final yK.e G() {
        return (yK.e) this.iconImageLoader.getValue();
    }

    public final void G0(int i2) {
        this.footerType = i2;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final com.kakao.talk.imagekiller.h getImageHttpWorker() {
        return this.imageHttpWorker;
    }

    public final void H0(View.OnLongClickListener onLongClickListener) {
        this.onLongClickListener = onLongClickListener;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final LayoutInflater getInflater() {
        return this.inflater;
    }

    public final void I0(Bf.n nVar) {
        this.recyclerItem = nVar;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final LeverageInfo getLeverageInfo() {
        return this.leverageInfo;
    }

    public final void J0(RelativeLayout buttonContainer, ButtonListItem buttonListItem) {
        ImageView imageView = (ImageView) buttonContainer.findViewById(2131364182);
        TextView textView = (TextView) buttonContainer.findViewById(2131367154);
        TextView textView2 = (TextView) buttonContainer.findViewById(2131363190);
        Button button = buttonListItem.getButton();
        if (button != null) {
            yK.e.u(G(), button.getIcon(), imageView, (yK.d) null, 4, (Object) null);
            textView.setText(button.f());
            String strC = button.c();
            if (strC == null || StringsKt__StringsKt.z0(strC)) {
                textView.setSingleLine(false);
                textView.setMaxLines(2);
                if (textView2 != null) {
                    s50.h.e(textView2);
                }
                P40.a aVar = P40.a.a;
                Intrinsics.g(textView);
                P40.a.p(aVar, textView, (String) null, 2, (Object) null);
            } else {
                textView.setSingleLine();
                textView2.setSingleLine();
                s50.h.o(textView2);
                textView2.setText(button.c());
                P40.a aVar2 = P40.a.a;
                Intrinsics.g(textView2);
                P40.a.p(aVar2, textView2, (String) null, 2, (Object) null);
            }
            A0(this, buttonContainer, buttonListItem.getLink(), false, 4, null);
        }
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final View.OnLongClickListener getOnLongClickListener() {
        return this.onLongClickListener;
    }

    public final void K0(String str) {
        Intrinsics.j(str, "<set-?>");
        this.searchKeyword = str;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final Bf.n getRecyclerItem() {
        return this.recyclerItem;
    }

    public final boolean L0() {
        return this.leverageInfo.Z();
    }

    public final List<ButtonListItem> M(List<ButtonListItem> buttonListItems) {
        ArrayList arrayList = new ArrayList();
        for (ButtonListItem buttonListItem : buttonListItems) {
            Button button = buttonListItem.getButton();
            if (button != null && button.j()) {
                arrayList.add(buttonListItem);
            }
        }
        return arrayList;
    }

    public final void M0(long profileId, Context context) {
        E e2 = E.a;
        i iVar = new i(context);
        Runnable runnable = new Runnable() { // from class: Ym.o
            @Override // java.lang.Runnable
            public final void run() {
                com.kakao.talk.bubble.leverage.view.content.n.N0(this.C);
            }
        };
        String serviceId = this.leverageInfo.getServiceId();
        if (serviceId == null) {
            serviceId = "";
        }
        E.s(e2, iVar, profileId, runnable, serviceId, Ip.d.CHAT_BUBBLE_MINI, false, (FragmentActivity) null, (Long) null, (Function1) null, 480, (Object) null);
    }

    /* JADX INFO: renamed from: N, reason: from getter */
    public final String getSearchKeyword() {
        return this.searchKeyword;
    }

    public final Object O0(View view, Button button, Continuation<? super Unit> continuation) {
        Object objG = ry0.i.g(d0.c(), new j(view, button, null), continuation);
        return objG == rx0.a.f() ? objG : Unit.a;
    }

    public final boolean P() {
        return C2844b.s(C().y1()) && this.leverageInfo.x();
    }

    public final void P0() {
        if (this.addChannelMutex.h()) {
            a.a.c(this.addChannelMutex, (Object) null, 1, (Object) null);
        }
    }

    public final boolean Q() {
        return C2844b.s(C().y1()) && this.leverageInfo.B();
    }

    public final void Q0(ViewGroup layout, boolean isBrightBackground) {
        if (layout == null) {
            return;
        }
        if (this.footerType != 1) {
            s50.h.e(layout);
        } else {
            s50.h.o(layout);
            ((TextView) layout.findViewById(2131361951)).setTextColor(isBrightBackground ? D2.b.getColor(this.context, 2131099977) : D2.b.getColor(this.context, 2131099976));
        }
    }

    public final boolean R() {
        return this.leverageInfo.C();
    }

    public final void R0(ViewGroup layout, boolean isBrightBackground) {
        String info;
        if (layout == null) {
            return;
        }
        if (this.footerType != 3 || (info = this.leverageInfo.getInfo()) == null || StringsKt__StringsKt.z0(info)) {
            s50.h.e(layout);
            return;
        }
        s50.h.o(layout);
        int color = isBrightBackground ? D2.b.getColor(this.context, 2131099977) : D2.b.getColor(this.context, 2131099976);
        TextView textView = (TextView) layout.findViewById(2131362341);
        textView.setTextColor(color);
        textView.setText(this.leverageInfo.getInfo());
        KLinkify kLinkify = KLinkify.a;
        Intrinsics.g(textView);
        KLinkify.l(kLinkify, textView, (KLinkify.h) null, 2, (Object) null);
        textView.setLinkTextColor(textView.getCurrentTextColor());
    }

    public final boolean S() {
        return this.leverageInfo.D();
    }

    public final boolean S0(ViewGroup buttonContainer, List<ButtonListItem> buttonListItems, int buttonType) {
        Boolean highlight;
        Boolean highlight2;
        Intrinsics.j(buttonContainer, "buttonContainer");
        if (buttonListItems == null) {
            w0(this, buttonContainer, false, 2, null);
            return false;
        }
        List<ButtonListItem> listE = E(buttonListItems);
        int size = listE.size() <= 5 ? listE.size() : 5;
        List<ButtonListItem> listM = M(listE);
        int size2 = listM.size();
        boolean z = size == size2;
        if (buttonType == 0 && size2 > 0 && !z) {
            View childAt = buttonContainer.getChildAt(0);
            if ((childAt != null ? ((LinearLayout) childAt).getChildCount() : 0) + (buttonContainer.getChildCount() - 1) != size) {
                w0(this, buttonContainer, false, 2, null);
                return false;
            }
        } else if (buttonContainer.getChildCount() != size) {
            w0(this, buttonContainer, false, 2, null);
            return false;
        }
        if (buttonType != 0 || size2 <= 0) {
            for (int i2 = 0; i2 < size; i2++) {
                ButtonListItem buttonListItem = listE.get(i2);
                Button button = buttonListItem.getButton();
                if (button == null || !button.j()) {
                    View childAt2 = buttonContainer.getChildAt(i2);
                    Intrinsics.h(childAt2, "null cannot be cast to non-null type android.widget.LinearLayout");
                    LinearLayout linearLayout = (LinearLayout) childAt2;
                    Button button2 = buttonListItem.getButton();
                    x0(linearLayout, buttonListItem, (button2 == null || (highlight = button2.getHighlight()) == null) ? false : highlight.booleanValue());
                } else {
                    View childAt3 = buttonContainer.getChildAt(i2);
                    Intrinsics.h(childAt3, "null cannot be cast to non-null type android.widget.RelativeLayout");
                    J0((RelativeLayout) childAt3, buttonListItem);
                }
            }
        } else {
            int i3 = 0;
            for (int i4 = 0; i4 < size; i4++) {
                ButtonListItem buttonListItem2 = listE.get(i4);
                Button button3 = buttonListItem2.getButton();
                if (button3 == null || !button3.j()) {
                    View childAt4 = buttonContainer.getChildAt(0);
                    Intrinsics.h(childAt4, "null cannot be cast to non-null type android.widget.LinearLayout");
                    int i5 = i3 + 1;
                    View childAt5 = ((LinearLayout) childAt4).getChildAt(i3);
                    Intrinsics.h(childAt5, "null cannot be cast to non-null type android.widget.LinearLayout");
                    LinearLayout linearLayout2 = (LinearLayout) childAt5;
                    Button button4 = buttonListItem2.getButton();
                    x0(linearLayout2, buttonListItem2, (button4 == null || (highlight2 = button4.getHighlight()) == null) ? false : highlight2.booleanValue());
                    i3 = i5;
                } else {
                    int iIndexOf = listM.indexOf(buttonListItem2);
                    if (!z) {
                        iIndexOf++;
                    }
                    View childAt6 = buttonContainer.getChildAt(iIndexOf);
                    Intrinsics.h(childAt6, "null cannot be cast to non-null type android.widget.RelativeLayout");
                    J0((RelativeLayout) childAt6, buttonListItem2);
                }
            }
        }
        return size > 0;
    }

    public boolean T() {
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void T0(ViewGroup layout) throws NoWhenBranchMatchedException {
        Intrinsics.j(layout, "layout");
        if (this.footerType != 2) {
            return;
        }
        U0(layout);
    }

    public final boolean U() {
        return this.leverageInfo.F();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void U0(ViewGroup layout) throws NoWhenBranchMatchedException {
        View viewFindViewById = layout.findViewById(2131362958);
        View viewFindViewById2 = layout.findViewById(2131366480);
        TextView textView = (TextView) layout.findViewById(2131366485);
        ProfileView profileViewFindViewById = layout.findViewById(2131366483);
        TextView textView2 = (TextView) layout.findViewById(2131366486);
        View viewFindViewById3 = layout.findViewById(2131366484);
        Intrinsics.g(viewFindViewById);
        s50.h.h(viewFindViewById, (View) null, 0, 0, 0, 30, 15, (Object) null);
        Intrinsics.g(viewFindViewById2);
        E0(viewFindViewById2, C1580b.a.ServiceName.getValue());
        A0(this, viewFindViewById2, null, false, 4, null);
        textView.setText(this.leverageInfo.getServiceName());
        viewFindViewById2.setContentDescription(this.leverageInfo.getServiceName());
        P40.a.p(P40.a.a, viewFindViewById2, (String) null, 2, (Object) null);
        String serviceIcon = this.leverageInfo.getServiceIcon();
        if (serviceIcon != null && !StringsKt__StringsKt.z0(serviceIcon)) {
            profileViewFindViewById.load(this.leverageInfo.getServiceIcon());
        }
        profileViewFindViewById.setDefaultProfileColor(2131101896);
        ServiceSetting serviceSetting = this.leverageInfo.getServiceSetting();
        Link serviceLink = this.leverageInfo.getServiceLink();
        if ((serviceSetting != null ? serviceSetting.getLink() : null) == null) {
            if (serviceLink == null || !serviceLink.isValid()) {
                return;
            }
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(V() ? 8 : 0);
            }
            if (textView2 != null) {
                s50.h.e(textView2);
            }
            if (viewFindViewById3 == null || viewFindViewById3.getVisibility() != 0) {
                return;
            }
            A0(this, viewFindViewById2, serviceLink, false, 4, null);
            return;
        }
        if (viewFindViewById3 != null) {
            s50.h.e(viewFindViewById3);
        }
        b.h hVarA = b.h.Companion.a(serviceSetting.getSenderReceiver());
        if (!V()) {
            int i2 = b.a[hVarA.ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    Intrinsics.g(textView2);
                    textView2.setVisibility(this.isMineChatLog ? 0 : 8);
                } else {
                    if (i2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Intrinsics.g(textView2);
                    textView2.setVisibility(this.isMineChatLog ? 8 : 0);
                }
            } else if (textView2 != null) {
                s50.h.o(textView2);
            }
        } else if (textView2 != null) {
            s50.h.e(textView2);
        }
        if (textView2 == null || textView2.getVisibility() != 0) {
            return;
        }
        if (serviceLink != null && serviceLink.isValid()) {
            A0(this, viewFindViewById2, serviceLink, false, 4, null);
        }
        E0(textView2, C1580b.a.SST.getValue());
        z0(textView2, serviceSetting.getLink(), false);
    }

    public boolean V() {
        return false;
    }

    public abstract void V0(ViewGroup layout);

    public final boolean W() {
        return e0() && !d0();
    }

    public final boolean X() {
        return this.leverageInfo.I();
    }

    public final boolean Y(String url) {
        Op.a chatRefererType;
        if (O3.C(C()) || url == null) {
            return false;
        }
        Uri uri = Uri.parse(url);
        com.kakao.talk.db.model.chatlog.c cVar = this.chatLog;
        if (cVar == null || (chatRefererType = cVar.getChatRefererType()) == null || chatRefererType != Op.a.AI_CHAT_BOT) {
            com.kakao.talk.db.model.chatlog.c cVar2 = this.chatLog;
            if ((cVar2 == null || cVar2.getReferer() != Op.a.BOT.getValue()) && ((Intrinsics.e("kakaotalk", uri.getScheme()) && Intrinsics.e("leverage", uri.getHost())) || Intrinsics.e("kakaobot", uri.getScheme()))) {
                return true;
            }
            Intrinsics.g(uri);
            return a0(uri) || b0(uri);
        }
        if (N20.c.h(url)) {
            return false;
        }
        C0800d c0800d = C0800d.a;
        if (!c0800d.e(C())) {
            return true;
        }
        C2730t c2730tC = C();
        com.kakao.talk.db.model.chatlog.c cVar3 = this.chatLog;
        if (c0800d.d(c2730tC, cVar3 != null ? cVar3.getUserId() : -1L)) {
            return false;
        }
        C3093Z.h(this.context.getString(2132017769), 0, null, 6, null);
        return true;
    }

    /* JADX INFO: renamed from: Z, reason: from getter */
    public final boolean getIsMineChatLog() {
        return this.isMineChatLog;
    }

    public final boolean a0(Uri uri) {
        if (Intrinsics.e(uri.getScheme(), "kakaoplus") && Intrinsics.e(uri.getHost(), "plusfriend")) {
            List<String> pathSegments = uri.getPathSegments();
            Intrinsics.i(pathSegments, "getPathSegments(...)");
            String str = (String) CollectionsKt.getOrNull(pathSegments, 0);
            List<String> pathSegments2 = uri.getPathSegments();
            Intrinsics.i(pathSegments2, "getPathSegments(...)");
            String str2 = (String) CollectionsKt.getOrNull(pathSegments2, 1);
            if (Intrinsics.e(str, "talk")) {
                return CollectionsKt.contains(CollectionsKt.listOf(new String[]{"chat", "bot"}), str2);
            }
            if (Intrinsics.e(str, "chat")) {
                return true;
            }
        }
        if (Intrinsics.e(uri.getHost(), C0710j.P)) {
            List<String> pathSegments3 = uri.getPathSegments();
            Intrinsics.i(pathSegments3, "getPathSegments(...)");
            if (Intrinsics.e(CollectionsKt.getOrNull(pathSegments3, 0), "talk")) {
                List<String> pathSegments4 = uri.getPathSegments();
                Intrinsics.i(pathSegments4, "getPathSegments(...)");
                if (Intrinsics.e(CollectionsKt.getOrNull(pathSegments4, 1), "bot")) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b0(Uri uri) {
        String queryParameter;
        if (!Intrinsics.e("kakaotalk", uri.getScheme()) || !Intrinsics.e("inappbrowser", uri.getHost()) || (queryParameter = uri.getQueryParameter("url")) == null) {
            return false;
        }
        Uri uri2 = Uri.parse(queryParameter);
        Intrinsics.i(uri2, "parse(...)");
        return a0(uri2);
    }

    public final boolean c0() {
        return Intrinsics.e("plusfriend_direct", this.leverageInfo.getServiceId());
    }

    public final boolean d0() {
        return e0() && this.leverageInfo.S();
    }

    public final boolean e0() {
        return C2844b.s(C().y1()) && this.leverageInfo.W();
    }

    public final boolean f0(String jumpUrl, boolean isExternalUrl) {
        if (jumpUrl == null || jumpUrl.length() == 0) {
            return false;
        }
        if (Bh.f.R.a(jumpUrl)) {
            Tp.a.a.b(new C1938i(28, jumpUrl));
            return true;
        }
        if (!isExternalUrl) {
            Uri uri = Uri.parse(jumpUrl);
            Intrinsics.g(uri);
            return Dr.c.a(uri, this.context, wm.a.a.c("talk_chatroom_msg"), true, a.b.a);
        }
        Uri uri2 = Uri.parse(jumpUrl);
        Intrinsics.g(uri2);
        this.context.startActivity(Dr.c.m(uri2));
        return true;
    }

    public final Object g0(Continuation<? super Friend> continuation) {
        return ry0.i.g(d0.b(), new e(null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h0(android.content.Context r10, kotlin.coroutines.Continuation<? super com.kakao.talk.db.model.Friend> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.kakao.talk.bubble.leverage.view.content.n.f
            if (r0 == 0) goto L13
            r0 = r11
            com.kakao.talk.bubble.leverage.view.content.n$f r0 = (com.kakao.talk.bubble.leverage.view.content.n.f) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            com.kakao.talk.bubble.leverage.view.content.n$f r0 = new com.kakao.talk.bubble.leverage.view.content.n$f
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r9 = r0.C
            r10 = r9
            android.content.Context r10 = (android.content.Context) r10
            kotlin.ResultKt.b(r11)
        L2d:
            r4 = r10
            goto L45
        L2f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L37:
            kotlin.ResultKt.b(r11)
            r0.C = r10
            r0.F = r3
            java.lang.Object r11 = r9.g0(r0)
            if (r11 != r1) goto L2d
            return r1
        L45:
            com.kakao.talk.db.model.Friend r11 = (com.kakao.talk.db.model.Friend) r11
            r9 = 0
            if (r11 != 0) goto L57
            r7 = 10
            r8 = 0
            r2 = 2132019104(0x7f1407a0, float:1.9676533E38)
            r3 = 0
            r5 = 0
            ry0.C3093Z.g(r2, r3, r4, r5, r7, r8)
            return r9
        L57:
            boolean r10 = r11.E0()
            if (r10 == 0) goto L6c
            com.kakao.talk.widget.dialog.ErrorAlertDialogHelper$Builder r10 = com.kakao.talk.widget.dialog.ErrorAlertDialogHelper.builderWithAppContext()
            r11 = 2132026167(0x7f142337, float:1.9690859E38)
            com.kakao.talk.widget.dialog.ErrorAlertDialogHelper$Builder r10 = r10.setMessage(r11)
            r10.show()
            return r9
        L6c:
            boolean r10 = r11.M0()
            if (r10 == 0) goto L7f
            r7 = 10
            r8 = 0
            r2 = 2132019105(0x7f1407a1, float:1.9676535E38)
            r3 = 0
            r5 = 0
            ry0.C3093Z.g(r2, r3, r4, r5, r7, r8)
            return r9
        L7f:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.bubble.leverage.view.content.n.h0(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void i0(ImageView view, Thumbnail thumbnail, final ImageView.ScaleType scaleType) {
        Intrinsics.j(view, "view");
        Intrinsics.j(thumbnail, "thumbnail");
        Intrinsics.j(scaleType, "scaleType");
        h.a aVar = new h.a(thumbnail.getThumbnailUrl());
        int width = thumbnail.getWidth();
        int height = thumbnail.getHeight();
        if (3840000 < width * height * L00.m.c(this.bitmapConfig)) {
            width /= 2;
            height /= 2;
        }
        aVar.u(width);
        aVar.s(height);
        aVar.y(10485760);
        com.kakao.talk.imagekiller.h hVar = this.imageHttpWorker;
        hVar.z(2131231856);
        hVar.p(aVar, view, new j.g() { // from class: Ym.h
            public final void b0(ImageView imageView, boolean z, Object obj) {
                com.kakao.talk.bubble.leverage.view.content.n.j0(this.C, scaleType, imageView, z, (h.a) obj);
            }
        });
    }

    public final boolean k0() {
        return !C1118q.k(this.leverageInfo);
    }

    public final void l0(View view, Link link, boolean useDefaultLink) {
        if (T()) {
            String str = null;
            if (link != null && !link.isValid()) {
                link = null;
            }
            if (useDefaultLink) {
                Link linkZ = z();
                if (linkZ == null || !linkZ.isValid()) {
                    linkZ = this.leverageInfo.getLink();
                }
                if (link == null) {
                    link = linkZ;
                }
            }
            if (link == null || !C1118q.k(this.leverageInfo)) {
                P40.a aVar = P40.a.a;
                Intrinsics.g(view);
                aVar.d(view);
                return;
            }
            if ((view != null ? view.getTag(2131365006) : null) != null) {
                Object tag = view != null ? view.getTag(2131365006) : null;
                Intrinsics.h(tag, "null cannot be cast to non-null type kotlin.String");
                str = (String) tag;
            }
            String lat = link.getLat();
            if (lat == null || StringsKt__StringsKt.z0(lat)) {
                n0(link, str);
            } else {
                o0(link, str);
            }
        }
    }

    public final boolean m0(String execUrl, boolean isExternalUrl) {
        LeverageAttachment leverageAttachmentW2;
        CalendarContent cal;
        List<CalendarUser> listP;
        if (execUrl == null || execUrl.length() == 0 || iy0.s.W(execUrl, "file://", true)) {
            return false;
        }
        Uri uri = Uri.parse(execUrl);
        k.a aVar = EK.k.a;
        Intent uri2 = null;
        if (!aVar.b(uri)) {
            aK.a aVar2 = aK.a.a;
            Intrinsics.g(uri);
            if (aVar2.f(uri)) {
                Tp.a.a.b(new C1938i(EnumC2825b.GCM_TAG_BITS_LENGTH, uri));
                return true;
            }
            if (Bh.f.R.a(execUrl)) {
                Tp.a.a.b(new C1938i(28, execUrl));
                return true;
            }
            if (isExternalUrl) {
                this.context.startActivity(Dr.c.m(uri));
                return true;
            }
            if (this.leverageInfo.R() && sP.v.a.I(execUrl)) {
                Tp.a.a.b(new C1938i(29, new Object[]{execUrl, -1L}));
                return true;
            }
            if (em.t.a().i().getDrawerModuleUtils().l(uri)) {
                com.kakao.talk.db.model.chatlog.c cVar = this.chatLog;
                if (cVar != null) {
                    Uri uriBuild = uri.buildUpon().appendQueryParameter("token", cVar.getMessage()).appendQueryParameter("create_date", em.t.a().i().getDrawerModuleUtils().t(cVar.get_attachmentJson())).build();
                    IntentUtils intentUtils = IntentUtils.a;
                    Context context = this.context;
                    Intrinsics.g(uriBuild);
                    this.context.startActivity(intentUtils.A(context, uriBuild));
                }
                return true;
            }
            if (yM.t.H().c().h(uri)) {
                Context context2 = this.context;
                QM.b bVarC = yM.t.H().c();
                Context context3 = this.context;
                String string = uri.toString();
                Intrinsics.i(string, "toString(...)");
                context2.startActivity(bVarC.c(context3, string));
                return true;
            }
            if (yM.t.A().getBubbleHelper().a(execUrl)) {
                com.kakao.talk.db.model.chatlog.c cVar2 = this.chatLog;
                com.kakao.talk.db.model.chatlog.h hVar = cVar2 instanceof com.kakao.talk.db.model.chatlog.h ? (com.kakao.talk.db.model.chatlog.h) cVar2 : null;
                CalendarUser calendarUser = (hVar == null || (leverageAttachmentW2 = hVar.w2()) == null || (cal = leverageAttachmentW2.getCal()) == null || (listP = cal.p()) == null) ? null : (CalendarUser) CollectionsKt.getOrNull(listP, 0);
                if (calendarUser != null) {
                    this.context.startActivity(yM.t.A().getCalendarIntent().a(this.context, execUrl, calendarUser));
                    return true;
                }
            } else {
                HashMap map = new HashMap();
                map.put("BillingReferer", "talk_chatroom_msg");
                map.put("chatRoomId", String.valueOf(C().getId()));
                com.kakao.talk.db.model.chatlog.c cVar3 = this.chatLog;
                if (cVar3 != null) {
                    String message = cVar3.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    map.put("message", message);
                    String attachment = cVar3.getAttachment();
                    map.put("attachment", attachment != null ? attachment : "");
                    map.put("chatLogType", String.valueOf(cVar3.getType()));
                    map.put("userId", String.valueOf(cVar3.getUserId()));
                    map.put("source_for_kakaomap", "chat");
                }
                if (this instanceof com.kakao.talk.bubble.leverage.view.content.e) {
                    map.put("cardPosition", String.valueOf(((com.kakao.talk.bubble.leverage.view.content.e) this).getCardPosition()));
                    map.put("carouselType", this.leverageInfo.getCarouselType());
                } else if (this instanceof v) {
                    map.put("chatRoomId", String.valueOf(C().getId()));
                }
                if (Intrinsics.e("kakaobot", uri.getScheme())) {
                    gf.f fVar = gf.f.a;
                    com.kakao.talk.db.model.chatlog.c cVar4 = this.chatLog;
                    String supplement = cVar4 != null ? cVar4.getSupplement() : null;
                    com.kakao.talk.db.model.chatlog.c cVar5 = this.chatLog;
                    return fVar.A(uri, supplement, cVar5 != null ? cVar5.getChatRefererType() : null, this.context, map);
                }
                if (Dr.c.a(uri, this.context, map, true, a.c.a)) {
                    gf.f fVar2 = gf.f.a;
                    com.kakao.talk.db.model.chatlog.c cVar6 = this.chatLog;
                    String supplement2 = cVar6 != null ? cVar6.getSupplement() : null;
                    com.kakao.talk.db.model.chatlog.c cVar7 = this.chatLog;
                    Op.a chatRefererType = cVar7 != null ? cVar7.getChatRefererType() : null;
                    Uri uri3 = Uri.parse(execUrl);
                    Intrinsics.i(uri3, "parse(...)");
                    fVar2.G(supplement2, chatRefererType, uri3);
                    return true;
                }
                if (Intrinsics.e("chatbot", uri.getHost())) {
                    C3093Z.h(this.context.getString(2132019406), 0, null, 6, null);
                    return true;
                }
            }
        } else if (aVar.a(uri, C().y1())) {
            return true;
        }
        if (iy0.s.Y(execUrl, "intent://", false, 2, (Object) null)) {
            try {
                uri2 = Intent.parseUri(execUrl, 1);
            } catch (Exception unused) {
            }
        } else {
            uri2 = (iy0.s.Y(execUrl, "http", false, 2, (Object) null) || iy0.s.Y(execUrl, "https", false, 2, (Object) null)) ? IntentUtils.F(this.context, execUrl, O3.C(C()), "cl") : new Intent("android.intent.action.VIEW", Uri.parse(execUrl));
        }
        if (uri2 != null) {
            uri2.addFlags(Op.c.SECRET_CHAT_TYPE);
            try {
                this.context.startActivity(uri2);
                return true;
            } catch (ActivityNotFoundException unused2) {
            }
        }
        return false;
    }

    public final void n0(Link link, String clickPos) {
        String lca = link.getLca();
        Pair<String, Boolean> pair = (lca == null || StringsKt__StringsKt.z0(lca)) ? null : new Pair<>(link.getLca(), Boolean.FALSE);
        Pair<String, Boolean> pairB = Wm.a.b(this.leverageInfo, link);
        String strA = Wm.a.a(this.leverageInfo, link);
        Pair<String, Boolean> pair2 = strA != null ? new Pair<>(strA, Boolean.FALSE) : null;
        if (pair == null) {
            pair = pairB;
        }
        if (Y((String) pair.g())) {
            Objects.toString(pair.g());
            return;
        }
        if (!m0((String) pair.g(), ((Boolean) pair.h()).booleanValue())) {
            if (pair2 != null) {
                pairB = pair2;
            }
            CharSequence charSequence = (CharSequence) pairB.g();
            if (charSequence != null && !StringsKt__StringsKt.z0(charSequence)) {
                f0((String) pairB.g(), ((Boolean) pairB.h()).booleanValue());
            }
            pair = pairB;
        }
        p0((String) pair.g(), clickPos);
    }

    public final void o(long profileId, Context context) {
        com.kakao.talk.db.model.chatlog.c cVar = this.chatLog;
        ry0.i.d(V1.a(), (CoroutineContext) null, (O) null, new c(context, profileId, w.n(new Pair[]{TuplesKt.a("sid", this.leverageInfo.getServiceId()), TuplesKt.a("did", this.leverageInfo.getDocId()), TuplesKt.a("sdid", this.leverageInfo.getSubDocId()), TuplesKt.a("tdid", this.leverageInfo.getTagDocId()), TuplesKt.a("clientMsgId", String.valueOf(cVar != null ? cVar.getId() : 0L))}), this, null), 3, (Object) null);
    }

    public final void o0(Link link, String clickPos) {
        g gVar = new g(link);
        com.kakao.talk.model.kakaolink.a aVar = com.kakao.talk.model.kakaolink.a.a;
        Context context = this.context;
        Intrinsics.h(context, "null cannot be cast to non-null type android.app.Activity");
        aVar.p(gVar, (Activity) context, C(), this.chatLog, (String) null, this.leverageInfo.getServiceId());
        p0(gVar.getUrl(), clickPos);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:94:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean p(android.view.ViewGroup r18, java.util.List<com.kakao.talk.bubble.leverage.model.component.ButtonListItem> r19, int r20) {
        /*
            Method dump skipped, instruction units count: 728
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.bubble.leverage.view.content.n.p(android.view.ViewGroup, java.util.List, int):boolean");
    }

    public void p0(String clickUrl, String clickPosition) {
        C1580b c1580b = C1580b.a;
        C2730t c2730tC = C();
        com.kakao.talk.db.model.chatlog.c cVar = this.chatLog;
        c1580b.e(c2730tC, cVar != null ? cVar.getId() : 0L, B().getValue(), this.isMineChatLog, this.leverageInfo, clickUrl, clickPosition, (EnumC2825b.GCM_TAG_BITS_LENGTH & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? 0 : 0);
    }

    public void q(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        if (this.footerType != 2) {
            return;
        }
        layout.addView(this.inflater.inflate(2131558881, layout, false));
    }

    public final void q0(View view) {
        if (view.getTag(2131365006) != null) {
            Object tag = view.getTag(2131365006);
            Intrinsics.h(tag, "null cannot be cast to non-null type kotlin.String");
            p0("", (String) tag);
        }
    }

    public void r(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        layout.setPadding(layout.getPaddingLeft(), layout.getPaddingTop(), layout.getPaddingRight(), (int) (11 * Resources.getSystem().getDisplayMetrics().density));
    }

    public final void r0(Runnable success) {
        Intrinsics.j(success, "success");
        C1580b c1580b = C1580b.a;
        C2730t c2730tC = C();
        com.kakao.talk.db.model.chatlog.c cVar = this.chatLog;
        c1580b.h(c2730tC, cVar != null ? cVar.getId() : 0L, B().getValue(), this.isMineChatLog, this.leverageInfo, success);
    }

    public void s(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
    }

    public final void s0(final View view, final Button button) {
        if (view == null) {
            return;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: Ym.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                com.kakao.talk.bubble.leverage.view.content.n.t0(this.C, view, button, view2);
            }
        });
    }

    public final boolean t() {
        return !this.leverageInfo.z();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u(final android.content.Context r17, final long r18, final com.kakao.talk.bubble.leverage.model.component.ButtonType r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
        /*
            r16 = this;
            r2 = r16
            r0 = r21
            boolean r1 = r0 instanceof com.kakao.talk.bubble.leverage.view.content.n.d
            if (r1 == 0) goto L18
            r1 = r0
            com.kakao.talk.bubble.leverage.view.content.n$d r1 = (com.kakao.talk.bubble.leverage.view.content.n.d) r1
            int r3 = r1.G
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r1.G = r3
        L16:
            r12 = r1
            goto L1e
        L18:
            com.kakao.talk.bubble.leverage.view.content.n$d r1 = new com.kakao.talk.bubble.leverage.view.content.n$d
            r1.<init>(r0)
            goto L16
        L1e:
            java.lang.Object r0 = r12.E
            java.lang.Object r15 = rx0.a.f()
            int r1 = r12.G
            r6 = 1
            if (r1 == 0) goto L42
            if (r1 != r6) goto L3a
            java.lang.Object r1 = r12.D
            android.content.Context r1 = (android.content.Context) r1
            java.lang.Object r2 = r12.C
            com.kakao.talk.bubble.leverage.view.content.n r2 = (com.kakao.talk.bubble.leverage.view.content.n) r2
            kotlin.ResultKt.b(r0)
            r3 = r1
            r1 = r0
            r0 = r2
            goto L79
        L3a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L42:
            kotlin.ResultKt.b(r0)
            EU.l r7 = EU.l.a
            java.lang.String r8 = java.lang.String.valueOf(r18)
            Ym.m r0 = new Ym.m
            r5 = r17
            r3 = r18
            r1 = r20
            r0.<init>()
            r5 = r0
            r0 = r2
            Ym.n r10 = new Ym.n
            r10.<init>()
            r12.C = r0
            r3 = r17
            r12.D = r3
            r12.G = r6
            r6 = 0
            r2 = r7
            r7 = 0
            r4 = r8
            r8 = 0
            r9 = 0
            java.lang.String r11 = "add_friend"
            r13 = 120(0x78, float:1.68E-43)
            r14 = 0
            java.lang.Object r1 = EU.l.f(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            if (r1 != r15) goto L77
            return r15
        L77:
            r3 = r17
        L79:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L90
            r6 = 10
            r7 = 0
            r1 = 2132019371(0x7f1408ab, float:1.9677075E38)
            r2 = 0
            r4 = 0
            ry0.C3093Z.g(r1, r2, r3, r4, r6, r7)
            r0.P0()
        L90:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.bubble.leverage.view.content.n.u(android.content.Context, long, com.kakao.talk.bubble.leverage.model.component.ButtonType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void u0(boolean z) {
        this.isBrightBackground = z;
    }

    public final void v0(ViewGroup buttonContainer, boolean isVisible) {
        int i2 = b.c[Rm.a.INSTANCE.d(this.leverageInfo).ordinal()];
        if (i2 == 1) {
            Object parent = buttonContainer.getParent();
            Intrinsics.h(parent, "null cannot be cast to non-null type android.view.View");
            ((View) parent).setVisibility(isVisible ? 0 : 8);
        } else {
            if (i2 != 2) {
                if (i2 == 3 || i2 == 4 || i2 == 5) {
                    buttonContainer.setVisibility(isVisible ? 0 : 8);
                    return;
                } else {
                    buttonContainer.setVisibility(isVisible ? 0 : 8);
                    return;
                }
            }
            if (this.leverageInfo.W()) {
                buttonContainer.setVisibility(isVisible ? 0 : 8);
                return;
            }
            Object parent2 = buttonContainer.getParent();
            Intrinsics.h(parent2, "null cannot be cast to non-null type android.view.View");
            ((View) parent2).setVisibility(isVisible ? 0 : 8);
        }
    }

    public void x(TextView view) {
        if (view != null) {
            view.setTag(2131366372, null);
        }
    }

    public final void x0(LinearLayout buttonContainer, ButtonListItem buttonListItem, boolean isHighlightButton) {
        boolean z;
        ImageView imageView = (ImageView) buttonContainer.findViewById(2131364182);
        TextView textView = (TextView) buttonContainer.findViewById(2131362514);
        Button button = buttonListItem.getButton();
        if (button != null) {
            String icon = button.getIcon();
            if (icon != null && !StringsKt__StringsKt.z0(icon) && !button.k()) {
                yK.e.u(G(), button.getIcon(), imageView, (yK.d) null, 4, (Object) null);
            } else if (imageView != null) {
                s50.h.e(imageView);
            }
            textView.setText(button.f());
            if (button.k()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" " + this.context.getResources().getString(2132024248));
                Drawable drawable = D2.b.getDrawable(this.context, 2131231694);
                z = true;
                if (drawable != null) {
                    drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                    spannableStringBuilder.setSpan(new CenterImageSpan(this.context, drawable), 0, 1, 33);
                }
                textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
                s0(buttonContainer, button);
            } else {
                A0(this, buttonContainer, buttonListItem.getLink(), false, 4, null);
                z = isHighlightButton;
            }
            buttonContainer.setBackgroundResource(z ? 2131235511 : 2131232176);
            P40.a aVar = P40.a.a;
            Intrinsics.g(textView);
            P40.a.p(aVar, textView, (String) null, 2, (Object) null);
        }
    }

    public final View y(ViewGroup viewGroup, int buttonType, ButtonListItem buttonListItem) {
        Button button = buttonListItem.getButton();
        if (button != null && button.j()) {
            View viewInflate = this.inflater.inflate(2131558895, viewGroup, false);
            Intrinsics.h(viewInflate, "null cannot be cast to non-null type android.widget.RelativeLayout");
            return (RelativeLayout) viewInflate;
        }
        if (buttonType == 0) {
            View viewInflate2 = this.inflater.inflate(2131558872, viewGroup, false);
            Intrinsics.h(viewInflate2, "null cannot be cast to non-null type android.widget.LinearLayout");
            return (LinearLayout) viewInflate2;
        }
        View viewInflate3 = this.inflater.inflate(2131558907, viewGroup, false);
        Intrinsics.h(viewInflate3, "null cannot be cast to non-null type android.widget.LinearLayout");
        return (LinearLayout) viewInflate3;
    }

    public final void y0(C2730t chatRoom, com.kakao.talk.db.model.chatlog.c chatLog, boolean isMineChatLog, Op.c chatMessageType) {
        Intrinsics.j(chatRoom, "chatRoom");
        Intrinsics.j(chatMessageType, "chatMessageType");
        this.chatRoom = chatRoom;
        this.chatLog = chatLog;
        this.isMineChatLog = isMineChatLog;
        this.chatMessageType = chatMessageType;
        F0();
    }

    public Link z() {
        return null;
    }

    @JvmOverloads
    public final void z0(final View view, final Link link, final boolean useDefaultLink) {
        if (view != null) {
            view.setOnClickListener(new KLinkify.d(new View.OnClickListener() { // from class: Ym.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    com.kakao.talk.bubble.leverage.view.content.n.B0(this.C, view, link, useDefaultLink, view2);
                }
            }));
        }
        if (view != null) {
            view.setOnLongClickListener(this.onLongClickListener);
        }
    }
}
