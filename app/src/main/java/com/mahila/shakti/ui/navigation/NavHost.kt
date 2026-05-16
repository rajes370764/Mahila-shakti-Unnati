package com.mahila.shakti.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.mahila.shakti.ui.screens.dashboard.DashboardScreen
import com.mahila.shakti.ui.screens.loans.AddLoanScreen
import com.mahila.shakti.ui.screens.loans.LoanListScreen
import com.mahila.shakti.ui.screens.members.AddEditMemberScreen
import com.mahila.shakti.ui.screens.members.MemberDetailScreen
import com.mahila.shakti.ui.screens.members.MemberListScreen
import com.mahila.shakti.ui.screens.onboarding.OnboardingScreen
import com.mahila.shakti.ui.screens.savings.SavingsEntryScreen

sealed class Screen(val route: String) {
    data object Onboarding    : Screen("onboarding")
    data object Dashboard     : Screen("dashboard")
    data object MemberList    : Screen("members")
    data object AddMember     : Screen("members/add")
    data object EditMember    : Screen("members/edit/{memberId}") {
        fun createRoute(id: Int) = "members/edit/$id"
    }
    data object MemberDetail  : Screen("members/{memberId}") {
        fun createRoute(id: Int) = "members/$id"
    }
    data object SavingsEntry  : Screen("savings_entry")
    data object LoanList      : Screen("loans")
    data object AddLoan       : Screen("add_loan/{memberId}") {
        fun createRoute(id: Int) = "add_loan/$id"
    }
    data object LoanDetail    : Screen("loan_details/{loanId}") {
        fun createRoute(id: Int) = "loan_details/$id"
    }
}

@Composable
fun MahilaNavHost(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Onboarding.route
    ) {
        composable(Screen.Onboarding.route) {
            OnboardingScreen(onContinue = {
                navController.navigate(Screen.Dashboard.route) {
                    popUpTo(Screen.Onboarding.route) { inclusive = true }
                }
            })
        }

        composable(Screen.Dashboard.route) {
            DashboardScreen(
                onNavigateToMembers  = { navController.navigate(Screen.MemberList.route) },
                onNavigateToSavings  = { navController.navigate(Screen.SavingsEntry.route) },
                onNavigateToLoans    = { navController.navigate(Screen.LoanList.route) }
            )
        }

        composable(Screen.MemberList.route) {
            MemberListScreen(
                onAddMember    = { navController.navigate(Screen.AddMember.route) },
                onMemberClick  = { id -> navController.navigate(Screen.MemberDetail.createRoute(id)) },
                onBack         = { navController.popBackStack() }
            )
        }

        composable(Screen.AddMember.route) {
            AddEditMemberScreen(
                memberId = null,
                onBack   = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.EditMember.route,
            arguments = listOf(navArgument("memberId") { type = NavType.IntType })
        ) { backStackEntry ->
            AddEditMemberScreen(
                memberId = backStackEntry.arguments?.getInt("memberId"),
                onBack   = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.MemberDetail.route,
            arguments = listOf(navArgument("memberId") { type = NavType.IntType })
        ) { backStackEntry ->
            MemberDetailScreen(
                memberId  = backStackEntry.arguments?.getInt("memberId") ?: 0,
                onBack    = { navController.popBackStack() },
                onEdit    = { id -> navController.navigate(Screen.EditMember.createRoute(id)) },
                onAddLoan = { id -> navController.navigate(Screen.AddLoan.createRoute(id)) }
            )
        }

        composable(Screen.SavingsEntry.route) {
            SavingsEntryScreen(onBack = { navController.popBackStack() })
        }

        composable(Screen.LoanList.route) {
            LoanListScreen(onBack = { navController.popBackStack() })
        }

        composable(
            route = Screen.AddLoan.route,
            arguments = listOf(navArgument("memberId") { type = NavType.IntType })
        ) { backStackEntry ->
            AddLoanScreen(
                memberId = backStackEntry.arguments?.getInt("memberId") ?: 0,
                onBack   = { navController.popBackStack() }
            )
        }
    }
}
