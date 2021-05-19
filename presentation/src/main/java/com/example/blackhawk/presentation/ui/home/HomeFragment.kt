package com.example.blackhawk.presentation.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.OnBackPressedCallback
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.presentation.R
import kotlinx.coroutines.launch

/**
 * @author e.smits
 * @version 1
 * @since 23-02-2021
 */

class HomeFragment : Fragment() {

    private val homeViewModel: HomeViewModel by viewModels()

    private val onBackPressedCallback = object : OnBackPressedCallback(true) {
        override fun handleOnBackPressed() {
            requireActivity().finish()
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        requireActivity().onBackPressedDispatcher.addCallback(onBackPressedCallback)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = ComposeView(context = requireContext()).apply {
        setContent {
            PhotographerCard()
        }
    }

    @Composable
    fun PhotographerCard() {
        Row {
            Surface(
                modifier = Modifier.size(50.dp),
                shape = CircleShape,
                color = MaterialTheme.colors.onSurface.copy(alpha = 0.2f)
            ) {

            }
            Column(
                modifier = Modifier
                    .padding(start = 8.dp)
                    .align(Alignment.CenterVertically)
            ) {
                Text(text = "Alfred Sisley", fontWeight = FontWeight.Bold)
                Text(
                    text = "3 minutes ago",
                    style = MaterialTheme.typography.body2.copy(
                        color = MaterialTheme.colors.primary.copy(alpha = 0.5f)
                    )
                )
            }
        }
    }

    @Composable
    fun NewsStory() {
        val coroutineScope = rememberCoroutineScope()
        MaterialTheme() {

            val typography = MaterialTheme.typography
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Image(
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .height(180.dp)
                        .fillMaxWidth()
                        .clip(shape = RoundedCornerShape(4.dp)),
                    painter = painterResource(id = R.drawable.header),
                    contentDescription = null
                )
                Spacer(Modifier.height(16.dp))

                Text(
                    "Dit is de titel van het nieuwsbericht, hele verhalen over het leven volgen nu en dat is natuurlijk gewoon te veel voor een titel",
                    style = typography.h6,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text("Dit is de beschrijving van het nieuwsbericht", style = typography.body2)
                Text("Datum van het nieuwsbericht", style = typography.body2)

                var lazyListState by remember {
                    mutableStateOf(LazyListState())
                }

                ScrollToTopButton {
                    coroutineScope.launch {
                        lazyListState.scrollToItem(0, 0)
                    }
                }
                Listje(
                    lazyListState,
                    listOf(
                        "Henk",
                        "Piet",
                        "klaas",
                        "karel",
                        "Erik",
                        "Jeroen",
                        "Hans",
                        "Bart",
                        "Henk",
                        "Piet",
                        "klaas",
                        "karel",
                        "Erik",
                        "Jeroen",
                        "Hans",
                        "Bart",
                        "Piet",
                        "klaas",
                        "karel",
                        "Erik",
                        "Jeroen",
                        "Hans",
                        "Henk",
                        "Piet",
                        "klaas",
                        "karel",
                        "Erik",
                        "Jeroen",
                        "Hans",
                        "Bart",
                        "Henk",
                        "Piet",
                        "klaas",
                        "karel",
                        "Erik",
                        "Jeroen",
                        "Hans",
                        "Bart",
                        "Piet",
                        "klaas",
                        "karel",
                        "Erik",
                        "Jeroen",
                        "Hans"
                    )
                )
            }
        }

    }

    @Composable
    fun ScrollToTopButton(
        scrollListToTop: () -> Unit
    ) {
        Button(onClick = {
            scrollListToTop()
        }) {
            Text(text = "Scroll list to top")
        }
    }

    @Composable
    fun Listje(state: LazyListState, names: List<String>, modifier: Modifier = Modifier) {
        LazyColumn(
            modifier = modifier,
            state = state
        ) {
            items(items = names) {
                Text(text = it)
            }
        }
    }

    @Preview(showBackground = true)
    @Composable
    fun DefaultPreview() {
        PhotographerCard()
    }
}