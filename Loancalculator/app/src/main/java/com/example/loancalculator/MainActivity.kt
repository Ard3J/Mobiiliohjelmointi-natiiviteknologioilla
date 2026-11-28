package com.example.loancalculator

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.loancalculator.ui.theme.LoancalculatorTheme
import kotlin.math.pow

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LoancalculatorTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LoanCalculatorScreen(modifier=Modifier.fillMaxSize().padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun LoanCalculatorScreen (
    modifier: Modifier = Modifier)
{
    var propertyPrice by remember {
        mutableFloatStateOf(200000f)
    }
    var downPayment by remember {
        mutableFloatStateOf(30000f)
    }
    var loanYear by remember {
        mutableFloatStateOf(25f)
    }
    var referenceRate by remember {
        mutableFloatStateOf(2.5f)
    }
    var bankMargin by remember {
        mutableFloatStateOf(0.7f)
    }
    var openingFee by remember {
        mutableFloatStateOf(500f)
    }
    var monthlyAccountFee by remember {
        mutableFloatStateOf(3f)
    }
    val context = LocalContext.current

    val loanPrincipal =
        (propertyPrice - downPayment)
            .coerceAtLeast(0f)
            .toDouble()
    val annualInterestRate =
        (referenceRate + bankMargin).toDouble()
    val monthlyInterestRate =
        annualInterestRate / 100.0 / 12
    val numberOfPayments =
        loanYear.toInt() * 12
    val monthlyLoanPayment =
        if (monthlyInterestRate == 0.0) {
            loanPrincipal / numberOfPayments
        } else {
            val factor =
                (1.0 + monthlyInterestRate)
                    .pow(numberOfPayments)
            loanPrincipal * monthlyInterestRate * factor / (factor - 1.0)
        }
    val estimatedMonthlyPayment =
        monthlyLoanPayment + monthlyAccountFee
    val totalInterest =
        monthlyLoanPayment * numberOfPayments - loanPrincipal
    val otherBankFees = openingFee + monthlyAccountFee * numberOfPayments
    val totalPaid = loanPrincipal +  totalInterest + otherBankFees

    Column(
        modifier = Modifier.padding(16.dp),
    ) {
        Text(text = "Loan Calculator")

        Text(text = "Property price: ${propertyPrice.toInt()} €")
        Slider(
            value = propertyPrice,
            onValueChange = {newPrice ->
                propertyPrice = newPrice

                if (downPayment > newPrice) {
                   downPayment = newPrice
                }
            },
            valueRange = 50000f .. 600000f,
            steps = 109
        )
        Text(text = "Downpayment: ${downPayment.toInt()} €")
        Slider(
            value = downPayment,
            onValueChange = {newValue ->
                downPayment = newValue
            },
            valueRange = 0f .. propertyPrice
        )
        Text(text = "Loan duration: ${loanYear.toInt()} years")
        Slider(
            value = loanYear,
            onValueChange = {newValue ->
                loanYear = newValue
            },
            valueRange = 5f .. 35f,
            steps = 31
        )
        Text(text = "Reference rate: %.1f %%".format(referenceRate))
        Slider(
            value = referenceRate,
            onValueChange = {newValue ->
                referenceRate = newValue
            },
            valueRange = 0f .. 8f,
            steps = 81
        )
        Text(text = "Bank margin: %.1f %%".format(bankMargin))
        Slider(
            value = bankMargin,
            onValueChange = {newValue ->
                bankMargin = newValue
            },
            valueRange = 0f .. 3f,
            steps = 29
        )
        Text(text = "Opening fee: ${openingFee.toInt()} €")
        Slider(
            value = openingFee,
            onValueChange = {newValue ->
                openingFee = newValue
            },
            valueRange = 0f .. 1500f,
            steps = 29
        )
        Text(text = "Monthly fee: ${monthlyAccountFee.toInt()} €")
        Slider(
            value = monthlyAccountFee,
            onValueChange = {newValue ->
                monthlyAccountFee = newValue
            },
            valueRange = 0f .. 15f,
            steps = 14
        )

        Text(text="Loan principal: %.2f €".format(loanPrincipal))
        Text(text="Annual interest rate: %.1f €".format(annualInterestRate))
        Text(text="Estimated monthly payment: %.2f €".format(estimatedMonthlyPayment))
        Text(text="Total Interest: %.2f €".format(totalInterest))
        Text(text="Other bank fees: %.2f €".format(otherBankFees))
        Text(text="Total paid: %.2f €".format(totalPaid))

        Button(
            onClick = {
                Toast.makeText(
                    context,
                    "Loan Application preview",
                    Toast.LENGTH_SHORT
                ).show()
            }
        ) {
            Text(text = "Apply for a loan")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LoancalculatorTheme {

    }
}