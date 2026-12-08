package com.kidsafe.quizrr;

import android.content.Context;
import android.graphics.Rect;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.webkit.WebView;

/**
 * WebView whose text-selection menu only keeps Cut / Copy / Paste / Select all.
 * Removes "Web search", "Share", "Translate", "Open" (smart link) and other
 * apps' actions, which could otherwise open Chrome or another app.
 */
public class LockedWebView extends WebView {

    public LockedWebView(Context context) {
        super(context);
    }

    @Override
    public ActionMode startActionMode(ActionMode.Callback callback, int type) {
        return super.startActionMode(new FilteringCallback(callback), type);
    }

    private void filterMenu(Menu menu) {
        Context c = getContext();
        String cut = c.getString(android.R.string.cut);
        String copy = c.getString(android.R.string.copy);
        String paste = c.getString(android.R.string.paste);
        String selectAll = c.getString(android.R.string.selectAll);

        for (int i = menu.size() - 1; i >= 0; i--) {
            MenuItem item = menu.getItem(i);
            int id = item.getItemId();
            boolean keep = id == android.R.id.cut || id == android.R.id.copy
                    || id == android.R.id.paste || id == android.R.id.selectAll;
            if (!keep && item.getIntent() == null) {
                CharSequence t = item.getTitle();
                String title = t == null ? "" : t.toString();
                keep = title.equalsIgnoreCase(cut) || title.equalsIgnoreCase(copy)
                        || title.equalsIgnoreCase(paste) || title.equalsIgnoreCase(selectAll);
            }
            if (!keep) item.setVisible(false);
        }
    }

    private class FilteringCallback extends ActionMode.Callback2 {
        private final ActionMode.Callback inner;

        FilteringCallback(ActionMode.Callback inner) {
            this.inner = inner;
        }

        @Override
        public boolean onCreateActionMode(ActionMode mode, Menu menu) {
            boolean result = inner.onCreateActionMode(mode, menu);
            filterMenu(menu);
            return result;
        }

        @Override
        public boolean onPrepareActionMode(ActionMode mode, Menu menu) {
            boolean result = inner.onPrepareActionMode(mode, menu);
            filterMenu(menu);
            return true;
        }

        @Override
        public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
            return inner.onActionItemClicked(mode, item);
        }

        @Override
        public void onDestroyActionMode(ActionMode mode) {
            inner.onDestroyActionMode(mode);
        }

        @Override
        public void onGetContentRect(ActionMode mode, View view, Rect outRect) {
            if (inner instanceof ActionMode.Callback2) {
                ((ActionMode.Callback2) inner).onGetContentRect(mode, view, outRect);
            } else {
                super.onGetContentRect(mode, view, outRect);
            }
        }
    }
}
