package com.example.blackhawk.presentation.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.OnBackPressedCallback
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester.Companion.createRefs
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.*
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.offset
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.ConstraintSet
import androidx.constraintlayout.compose.Dimension
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.presentation.R
import com.google.accompanist.coil.rememberCoilPainter
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

/**
 * @author e.smits
 * @version 1
 * @since 23-02-2021
 */

class HomeFragment : Fragment() {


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
            DefaultPreview()
        }
    }


    @Preview(showBackground = true)
    @Composable
    fun DefaultPreview() {

    }

    @Composable
    fun TwoTexts(modifier: Modifier = Modifier, text1: String, text2: String) {
        Row(modifier = modifier) {
            Text(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 4.dp)
                    .wrapContentWidth(Alignment.Start),
                text = text1
            )
            Divider(
                color = Color.Black, modifier = Modifier
                    .fillMaxHeight()
                    .width(1.dp)
            )
            Text(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 4.dp)
                    .wrapContentWidth(Alignment.End),
                text = text2
            )
        }
    }


    @Composable
    fun DecoupledConstraintLayout() {
        BoxWithConstraints {
            val constraints = if (maxWidth < maxHeight) {
                decoupledConstraints(margin = 16.dp) // Portrait
            } else {
                decoupledConstraints(margin = 32.dp) // Landscape
            }
            ConstraintLayout(constraintSet = constraints) {
                Button(
                    onClick = {},
                    modifier = Modifier.layoutId("button")
                ) {
                    Text(text = "Button")
                }

                Text("Text", Modifier.layoutId("text"))
            }
        }
    }

    private fun decoupledConstraints(margin: Dp): ConstraintSet {
        return ConstraintSet {
            val button = createRefFor("button")
            val text = createRefFor("text")
            constrain(button) { top.linkTo(parent.top, margin = margin) }
            constrain(text) { top.linkTo(button.bottom, margin) }
        }
    }

    @Composable
    fun LargeConstraintLayout() {
        ConstraintLayout {
            val text = createRef()
            val guideline = createGuidelineFromStart(fraction = 0.5f)
            Text(text = "This is a very very very very very very very very very very long text",
                modifier = Modifier.constrainAs(text) {
                    linkTo(start = guideline, end = parent.end)
                    width = Dimension.preferredWrapContent
                })
        }
    }

    @Composable
    fun ConstraintLayoutContent() {
        ConstraintLayout {
            val (button1, button2, text) = createRefs()

            Button(
                onClick = { /*TODO*/ },
                modifier = Modifier.constrainAs(button1) {
                    top.linkTo(parent.top, margin = 16.dp)
                }
            ) {
                Text("Button 1")
            }

            Text("Text", Modifier.constrainAs(text) {
                top.linkTo(button1.bottom, margin = 16.dp)
                centerAround(button1.end)
            })
            val barrier = createEndBarrier(button1, text)
            Button(
                onClick = {},
                modifier = Modifier.constrainAs(button2) {
                    top.linkTo(parent.top, margin = 16.dp)
                    start.linkTo(barrier)
                }
            ) {
                Text(text = "Button 2")
            }
        }
    }

    @Composable
    fun Chip(modifier: Modifier = Modifier, text: String) {
        Card(
            modifier = modifier,
            border = BorderStroke(color = Color.Black, width = Dp.Hairline),
            shape = RoundedCornerShape(8.dp)
        ) {
            Row(
                modifier = Modifier.padding(start = 8.dp, top = 4.dp, end = 8.dp, bottom = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(16.dp, 16.dp)
                        .background(color = MaterialTheme.colors.secondary)
                )
                Spacer(Modifier.width(4.dp))
                Text(text = text)
            }

        }
    }

    @Composable
    fun StaggeredGrid(
        modifier: Modifier = Modifier,
        rows: Int = 3,
        content: @Composable () -> Unit
    ) {
        Layout(
            modifier = modifier,
            content = content
        ) { measurables, constraints ->

            // Keep track of the width of each row
            val rowWidths = IntArray(rows) { 0 }

            // Keep track of the max height of each row
            val rowMaxHeights = IntArray(rows) { 0 }

            val placeables = measurables.mapIndexed { index, measurable ->
                val placeable = measurable.measure(constraints)
                // split all the internal composables (placeables) indexes into the amount of rows and therefore distrubte the placeables along the rows
                val row = index % rows
                rowWidths[row] += placeable.width
                rowMaxHeights[row] = kotlin.math.max(rowMaxHeights[row], placeable.height)
                placeable
            }

            val width = rowWidths.maxOrNull()
                ?.coerceIn(constraints.minWidth.rangeTo(constraints.maxWidth))
                ?: constraints.minWidth
            val height = rowMaxHeights.sumBy { it }
                .coerceIn(constraints.minHeight.rangeTo(constraints.maxHeight))

            val rowY = IntArray(rows) { 0 }
            for (i in 1 until rows) {
                rowY[i] = rowY[i - 1] + rowMaxHeights[i - 1]
            }
            layout(width = width, height = height) {
                val rowX = IntArray(rows) { 0 }
                placeables.forEachIndexed { index, placeable ->
                    val row = index % rows
                    placeable.placeRelative(
                        x = rowX[row],
                        y = rowY[row]
                    )
                    rowX[row] += placeable.width
                }
            }
        }
    }

    @Composable
    fun MyOwnColumn(
        modifier: Modifier = Modifier,
        content: @Composable () -> Unit
    ) {
        Layout(
            modifier = modifier,
            content = content
        ) { measurables, constraints ->
            //Don't constrain child views further, measure them with given constraints
            //list of measured children ready to be placed
            val placeables = measurables.map { measurable ->
                //measure each child and return a placeable
                measurable.measure(constraints.offset())
            }
            var yPosition = 0
            layout(constraints.maxWidth, constraints.maxHeight) {
                placeables.forEach { placeable ->
                    placeable.placeRelative(x = 0, y = yPosition)
                    yPosition += placeable.height
                }
            }
        }
    }

    @Composable
    fun TextWithPaddingToBaselinePreview() {
        Text("Hi there!", Modifier.firstBaselineToTop(32.dp))
    }

    @Composable
    fun TextWithNormalPaddingPreview() {
        Text("Hi there!", Modifier.padding(top = 32.dp))
    }

    @Composable
    fun LayoutsCodeLab() {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(text = "LayoutsCodelab")
                    },
                    actions = {
                        IconButton(onClick = { /*TODO*/ }) {
                            Icon(Icons.Filled.Settings, contentDescription = null)
                        }
                    }
                )
            },
            bottomBar = {
                BottomNavigation(modifier = Modifier.padding(8.dp)) {
                    BottomNavigationItem(selected = true, onClick = { /*TODO*/ }, icon = {
                        Icon(Icons.Filled.Home, contentDescription = null)
                    })
                    BottomNavigationItem(selected = false, onClick = { /*TODO*/ }, icon = {
                        Icon(Icons.Filled.ShoppingCart, contentDescription = null)
                    })
                    BottomNavigationItem(selected = false, onClick = { /*TODO*/ }, icon = {
                        Icon(Icons.Filled.ShoppingBag, contentDescription = null)
                    })
                    BottomNavigationItem(selected = false, onClick = { /*TODO*/ }, icon = {
                        Icon(Icons.Filled.Home, contentDescription = null)
                    })
                }
            },

            ) { innerPadding ->
            BodyContent(
                modifier = Modifier
                    .padding(innerPadding)
                    .padding(8.dp)
            )
        }
    }

    @Composable
    fun SimpleList(modifier: Modifier = Modifier) {
        val listSize = 100
        val coroutineScope = rememberCoroutineScope()
        val scrollState = rememberLazyListState()
        Column(modifier = modifier) {
            Row {
                Button(onClick = {
                    coroutineScope.launch {
                        scrollState.animateScrollToItem(0)
                    }
                }) {
                    Text(text = "ScrollToTheTop")
                }
                Button(onClick = {
                    coroutineScope.launch {
                        scrollState.animateScrollToItem(listSize - 1)
                    }
                }) {
                    Text(text = "ScrollToTheBottom")
                }
            }
            LazyColumn(modifier = modifier, state = scrollState) {
                items(listSize) { index ->
                    ImageListItem(index)
                }
            }
        }
    }

    fun Modifier.firstBaselineToTop(
        firstBaselintToTop: Dp
    ) = this then (
            layout { measurable, constraints ->
                val placeable = measurable.measure(constraints = constraints)

                // Check the composable has a first baseline
                check(placeable[FirstBaseline] != AlignmentLine.Unspecified)
                val firstBaseline = placeable[FirstBaseline]

                // Height of the composable with padding - first baseline
                val placeableY = firstBaselintToTop.roundToPx() - firstBaseline
                val height = placeable.height + placeableY
                layout(placeable.width, height) {
                    placeable.placeRelative(0, placeableY)
                }
            }
            )


    @Composable
    fun ImageListItem(index: Int) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = rememberCoilPainter(
                    request = "https://developer.android.com/images/brand/Android_Robot.png",
                    previewPlaceholder = R.drawable.ic_launcher_foreground
                ),
                contentDescription = "Android Logo",
                modifier = Modifier.size(50.dp)
            )
            Spacer(Modifier.width(10.dp))
            Text(text = "Item #$index", style = MaterialTheme.typography.subtitle1)
        }
    }

    @Composable
    fun BodyContent(modifier: Modifier = Modifier) {
        Column(modifier = modifier) {
            Text(text = "Hi there!")
            Text(text = "Thanks for going through the Layouts codelab")
        }
    }

    @Composable
    fun PhotographerCard(modifier: Modifier = Modifier) {
        Row(
            modifier = modifier
                .padding(8.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(MaterialTheme.colors.surface)
                .clickable { /** ignore */ }
                .padding(16.dp)
        ) {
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
}