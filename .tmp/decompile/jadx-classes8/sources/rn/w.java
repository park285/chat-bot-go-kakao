package rn;

import android.app.Activity;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kakao.talk.bubble.sharp.model.SearchResultBody;
import com.kakao.talk.bubble.sharp.model.ShareMessageAttachment;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: SportsSearchViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0001/B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ#\u0010\u0013\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010!\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020\f2\u0006\u0010&\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b'\u0010\"J\u0017\u0010)\u001a\u00020(2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020(2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b+\u0010*R\u0016\u0010.\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u00060"}, d2 = {"Lrn/w;", "Lrn/t;", "Landroid/app/Activity;", "activity", "Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;", "shareMessageAttachment", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "<init>", "(Landroid/app/Activity;Lcom/kakao/talk/bubble/sharp/model/ShareMessageAttachment;Lcom/kakao/talk/db/model/chatlog/c;)V", "Landroid/view/ViewGroup;", "layout", "", "g", "(Landroid/view/ViewGroup;)V", "R", "Landroid/widget/TextView;", "tvScore1", "tvScore2", "X", "(Landroid/widget/TextView;Landroid/widget/TextView;)V", "Landroid/view/View;", "gameStatusLayout", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultAdditionalScore;", "asObject", "", "", "asScoreArray", "U", "(Landroid/view/View;Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultAdditionalScore;Ljava/util/List;)V", "scoreView", "Lrn/w$a;", "code", "W", "(Landroid/widget/TextView;Lrn/w$a;)V", "bgView", "Y", "(Landroid/view/View;Lrn/w$a;)V", "descriptionView", "V", "", "T", "(Lrn/w$a;)I", "S", "m", "Lrn/w$a;", "gameStatusCode", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class w extends t {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public a gameStatusCode;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: SportsSearchViewItem.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lrn/w$a;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "setValue", "(Ljava/lang/String;)V", "Companion", "a", "CODE_BEFORE_GAME", "CODE_DURING_GAME", "CODE_AFTER_GAME", "CODE_CANCELED", "CODE_POSTED", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private String value;
        public static final a CODE_BEFORE_GAME = new a("CODE_BEFORE_GAME", 0, "BEFO");
        public static final a CODE_DURING_GAME = new a("CODE_DURING_GAME", 1, "PLAY");
        public static final a CODE_AFTER_GAME = new a("CODE_AFTER_GAME", 2, "FINA");
        public static final a CODE_CANCELED = new a("CODE_CANCELED", 3, "CANC");
        public static final a CODE_POSTED = new a("CODE_POSTED", 4, "POST");

        /* JADX INFO: renamed from: rn.w$a$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: SportsSearchViewItem.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lrn/w$a$a;", "", "<init>", "()V", "", "value", "Lrn/w$a;", "a", "(Ljava/lang/String;)Lrn/w$a;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final a a(String value) {
                a aVar;
                Intrinsics.j(value, "value");
                a[] aVarArrValues = a.values();
                int length = aVarArrValues.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        aVar = null;
                        break;
                    }
                    aVar = aVarArrValues[i];
                    if (iy0.s.J(aVar.getValue(), value, true)) {
                        break;
                    }
                    i++;
                }
                return aVar == null ? a.CODE_BEFORE_GAME : aVar;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ a[] $values() {
            return new a[]{CODE_BEFORE_GAME, CODE_DURING_GAME, CODE_AFTER_GAME, CODE_CANCELED, CODE_POSTED};
        }

        static {
            a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = EnumEntriesKt.a(aVarArr$values);
            INSTANCE = new Companion(null);
        }

        private a(String str, int i, String str2) {
            this.value = str2;
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        public final String getValue() {
            return this.value;
        }

        public final void setValue(String str) {
            Intrinsics.j(str, "<set-?>");
            this.value = str;
        }
    }

    /* JADX INFO: compiled from: SportsSearchViewItem.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.CODE_DURING_GAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.CODE_AFTER_GAME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.CODE_BEFORE_GAME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.CODE_CANCELED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[a.CODE_POSTED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Activity activity, ShareMessageAttachment shareMessageAttachment, com.kakao.talk.db.model.chatlog.c cVar) {
        super(activity, shareMessageAttachment, cVar);
        Intrinsics.j(activity, "activity");
        Intrinsics.j(shareMessageAttachment, "shareMessageAttachment");
        this.gameStatusCode = a.CODE_BEFORE_GAME;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // rn.t
    public void R(ViewGroup layout) throws NoWhenBranchMatchedException {
        List<String> listC;
        Intrinsics.j(layout, "layout");
        SearchResultBody searchResultBodyN = n(0);
        if (searchResultBodyN == null) {
            return;
        }
        View childAt = layout.getChildAt(0);
        String leagueCode = searchResultBodyN.getLeagueCode();
        boolean z = leagueCode == null || StringsKt__StringsKt.z0(leagueCode);
        SearchResultBody.SearchResultGameStatus gameStatus = searchResultBodyN.getGameStatus();
        String code = gameStatus != null ? gameStatus.getCode() : null;
        String description = gameStatus != null ? gameStatus.getDescription() : null;
        if (code != null && !StringsKt__StringsKt.z0(code)) {
            this.gameStatusCode = a.INSTANCE.a(code);
        }
        String description2 = searchResultBodyN.getDescription();
        TextView textView = (TextView) childAt.findViewById(2131363190);
        if (description2 == null || StringsKt__StringsKt.z0(description2)) {
            textView.setVisibility(8);
        } else {
            textView.setText(description2);
            textView.setVisibility(0);
            Intrinsics.g(textView);
            V(textView, this.gameStatusCode);
        }
        int iS = S(this.gameStatusCode);
        View viewFindViewById = childAt.findViewById(2131366954);
        ((TextView) viewFindViewById.findViewById(2131366957)).setTextColor(T(this.gameStatusCode));
        TextView textView2 = (TextView) viewFindViewById.findViewById(2131366955);
        textView2.setBackgroundResource(iS);
        if (description != null && !StringsKt__StringsKt.z0(description)) {
            textView2.setText(description);
        }
        View viewFindViewById2 = childAt.findViewById(2131366690);
        Intrinsics.g(viewFindViewById2);
        Y(viewFindViewById2, this.gameStatusCode);
        if (getAttachment().getFooter() == null && StringsKt__StringsKt.z0(description2)) {
            childAt.findViewById(2131366951).setVisibility(8);
        }
        SearchResultBody.SearchResultAdditionalScore additionalScore = searchResultBodyN.getAdditionalScore();
        String description3 = additionalScore != null ? additionalScore.getDescription() : null;
        if (description3 != null && !StringsKt__StringsKt.z0(description3)) {
            viewFindViewById.findViewById(2131362103).setVisibility(8);
            viewFindViewById.findViewById(2131362104).setVisibility(8);
            ((TextView) viewFindViewById.findViewById(2131362105)).setText(description3);
        } else if (additionalScore != null && (listC = additionalScore.c()) != null) {
            Intrinsics.g(viewFindViewById);
            U(viewFindViewById, additionalScore, listC);
        }
        List<SearchResultBody.SearchResultTeamInfo> listW = searchResultBodyN.w();
        if (listW == null) {
            return;
        }
        TextView[] textViewArr = new TextView[2];
        int size = listW.size();
        int i = 0;
        for (int i2 = 2; i < size && i < i2; i2 = 2) {
            int i3 = i + 1;
            View viewFindViewById3 = childAt.findViewById(getActivity().getResources().getIdentifier("team_score_layout_" + i3, "id", getActivity().getPackageName()));
            SearchResultBody.SearchResultTeamInfo searchResultTeamInfo = listW.get(i);
            String title = searchResultTeamInfo.getTitle();
            String imageUrl = searchResultTeamInfo.getImageUrl();
            String description4 = searchResultTeamInfo.getDescription();
            String score = searchResultTeamInfo.getScore();
            if (title != null && title.length() != 0) {
                ((TextView) viewFindViewById3.findViewById(2131366956)).setText(title);
            }
            if (imageUrl != null && imageUrl.length() > 0) {
                ImageView imageView = (ImageView) viewFindViewById3.findViewById(2131366949);
                Intrinsics.g(imageView);
                x(imageUrl, imageView, 2131231640);
                if (!z) {
                    imageView.setBackground(null);
                }
            }
            TextView textView3 = (TextView) viewFindViewById3.findViewById(2131366948);
            if (description4 != null && description4.length() != 0) {
                textView3.setVisibility(0);
                textView3.setText(description4);
            }
            if (score != null && score.length() != 0) {
                TextView textView4 = (TextView) viewFindViewById3.findViewById(2131366950);
                textViewArr[i] = textView4;
                textView4.setText(score);
                Intrinsics.g(textView4);
                W(textView4, this.gameStatusCode);
            }
            i = i3;
        }
        if (listW.size() >= 2) {
            X(textViewArr[0], textViewArr[1]);
        }
        Intrinsics.g(childAt);
        H(childAt, searchResultBodyN, kotlin.collections.w.l(new Pair[]{TuplesKt.a("t", "r1")}));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final int S(a code) throws NoWhenBranchMatchedException {
        int i = b.a[code.ordinal()];
        if (i == 1) {
            return 2131231287;
        }
        if (i == 2) {
            return 2131231288;
        }
        if (i == 3) {
            return 2131231286;
        }
        if (i == 4 || i == 5) {
            return 2131231288;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final int T(a code) throws NoWhenBranchMatchedException {
        int i = b.a[code.ordinal()];
        if (i == 1) {
            return Color.parseColor("#3971b7");
        }
        if (i != 2) {
            if (i == 3) {
                return Color.parseColor("#909397");
            }
            if (i != 4 && i != 5) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return Color.parseColor("#5f646b");
    }

    public final void U(View gameStatusLayout, SearchResultBody.SearchResultAdditionalScore asObject, List<String> asScoreArray) {
        String type = asObject.getType();
        if (asScoreArray.size() >= 2) {
            String str = asScoreArray.get(0);
            TextView textView = (TextView) gameStatusLayout.findViewById(2131362103);
            String str2 = asScoreArray.get(1);
            TextView textView2 = (TextView) gameStatusLayout.findViewById(2131362104);
            textView.setText(str);
            textView2.setText(str2);
            textView.setVisibility(0);
            textView2.setVisibility(0);
            X(textView, textView2);
        }
        ((TextView) gameStatusLayout.findViewById(2131362105)).setText(type);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void V(TextView descriptionView, a code) throws NoWhenBranchMatchedException {
        int i = b.a[code.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4 && i != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
            descriptionView.setTextColor(Color.parseColor("#888888"));
            return;
        }
        descriptionView.setTextColor(Color.parseColor("#3971b7"));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void W(TextView scoreView, a code) throws NoWhenBranchMatchedException {
        int i = b.a[code.ordinal()];
        if (i == 1 || i == 2) {
            scoreView.setTextSize(0, getActivity().getResources().getDimensionPixelSize(2131165994));
        } else {
            if (i != 3 && i != 4 && i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            scoreView.setTextSize(0, getActivity().getResources().getDimensionPixelSize(2131165967));
        }
    }

    public final void X(TextView tvScore1, TextView tvScore2) {
        if (this.gameStatusCode != a.CODE_AFTER_GAME || tvScore1 == null || tvScore2 == null) {
            return;
        }
        String string = tvScore1.getText().toString();
        String string2 = tvScore2.getText().toString();
        if (TextUtils.isDigitsOnly(string) && TextUtils.isDigitsOnly(string2)) {
            int i = Integer.parseInt(string);
            int i2 = Integer.parseInt(string2);
            if (i > i2) {
                tvScore1.setTextColor(Color.parseColor("#e64545"));
            } else if (i2 > i) {
                tvScore2.setTextColor(Color.parseColor("#e64545"));
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void Y(View bgView, a code) throws NoWhenBranchMatchedException {
        int i = b.a[code.ordinal()];
        if (i == 1) {
            bgView.setBackgroundColor(Color.parseColor("#5484c0"));
            return;
        }
        if (i != 2) {
            if (i == 3) {
                bgView.setBackgroundColor(Color.parseColor("#909397"));
                return;
            } else if (i != 4 && i != 5) {
                throw new NoWhenBranchMatchedException();
            }
        }
        bgView.setBackgroundColor(Color.parseColor("#5f646b"));
    }

    @Override // rn.t
    public void g(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        layout.removeAllViews();
        layout.addView(getInflater().inflate(2131558967, layout, false));
    }
}
